#!/usr/bin/env python3 

# Importing the necessary modules 
import os 
import jwt  
import bcrypt
import datetime 
from database.connect import db 
from flask import jsonify, request, Blueprint

# Creating the login blueprint route 
login = Blueprint("login", __name__)

# Getting the secret key 
secretKey = os.getenv("secretKey")

# Creating the root route for the login 
@login.route("/", methods=["POST"])
def loginPage():
    # Using try except block to execute the whole code 
    try: 
        # Getting the user data 
        userInputData = request.get_json() 

        # Getting the individual data 
        email = userInputData.get("email")
        password = userInputData.get("password")

        # Checking the email data 
        if not email: 
            # Build the response message 
            responseMessage = {
                "status": "error", 
                "message": "email address is missing", 
                "statusCode": 400
            }

            # Sending the response message 
            return jsonify(responseMessage), 400; 

        # Checking the password data 
        elif not password: 
            # Building the response message 
            responseMessage = {
                "status": "error", 
                "message": "Password is missing", 
                "statusCode": 400
            }

            # Sending the response message 
            return jsonify(responseMessage), 400; 

        # Else if all conditions were met, execute the block of 
        # code below 
        else: 
            # Checking to see if the user is already on the database 
            userData = db.getUserDataForLogin(
                email=email
            ) 

            # If the user data exists 
            if userData.get("exists"): 
                # Getting the password hash 
                hexString = userData.get("userData").get("password")

                # Removing the trailing character 
                if hexString.startswith("\\x"): 
                    cleanHex = hexString[2:]

                # Else, execute the block of code below 
                else: 
                    # Clean the hex string 
                    cleanHex = hexString

                # Converting the hex value into bytes 
                passwordHash = bytes.fromhex(cleanHex) 
                password = password.encode("utf-8")

                # Verifying the password hash 
                condition = bcrypt.checkpw(password, passwordHash)

                # Checking the condition if the password verification is correct 
                if (condition): 
                    # Generate a token for the user and send it back 
                    # to the client 
                    payload = {
                        "email": email, 
                        "fullname": userData.get("userData").get("fullname"), 
                        "exp": datetime.datetime.now(datetime.timezone.utc) + datetime.timedelta(days=31),
                        "isLoggedIn": True
                    }

                    # Encoding the payload 
                    encodedJwt = jwt.encode(
                        payload, 
                        secretKey, 
                        algorithm="HS256"
                    )

                    # Building the response data 
                    responseMessage = {
                        "status": "success", 
                        "message": "User logged in successfully", 
                        "token": encodedJwt, 
                        "statusCode": 200
                    }

                    # Sending the response message 
                    return jsonify(responseMessage), 200; 

                # Else if the user password is not correct 
                # Execute the block of code below 
                else: 
                    # Build the response message 
                    responseMessage = {
                        "status": "error", 
                        "message": "Invalid email or password", 
                        "statusCode": 401
                    }

                    # Sending the response message 
                    return jsonify(responseMessage), 401; 

            # Else if the user's data does not exist on the database 
            else: 
                # Building the response message 
                responseMessage = {
                    "status": "error", 
                    "message": "Invalid email or password", 
                    "statusCode": 401
                }

                # Sending the response message 
                return jsonify(responseMessage), 401; 


    # Except exception as error 
    except Exception as error: 
        # Building the response message 
        responseMessage = {
            "status": "error", 
            "message": "Error connecting to the server", 
            "statusCode": 500
        }

        # Sending the response message 
        return jsonify(responseMessage), 500; 