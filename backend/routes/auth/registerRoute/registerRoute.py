#!/usr/bin/env python3 

# Importing the necessary modules 
import re
import os 
import jwt 
import json 
import bcrypt
from datetime import datetime
from database.connect import db
from flask import jsonify, request, Blueprint

# Creating the register blueprint route 
register = Blueprint("register", __name__)

# Creating the root route for the register 
@register.route("/", methods=["POST"])
def registerPage():
    # Using try except block to execute the whole code 
    try: 
        # Getting the user data 
        userData = request.get_json()

        # Getting the individual data 
        fullname = userData.get("fullname")
        email = userData.get("email")
        password = userData.get("password")

        # Checking the form data 
        if not fullname: 
            # Build the response message 
            responseMessage = {
                "status": "error", 
                "message": "Fullname is missing", 
                "statusCode": 400
            }

            # Sending the response message 
            return jsonify(responseMessage), 404; 

        # Checking the email 
        elif not email: 
            # Build the response message 
            responseMessage = {
                "status": "error", 
                "message": "Email address is missing", 
                "statusCode": 400
            }

            # Sending the response message 
            return jsonify(responseMessage), 400; 

        # Checking the password 
        elif not password: 
            # Build the response message 
            responseMessage = {
                "status": "error", 
                "message": "Password is missing", 
                "statusCode": 400
            }

            # Sending the response message 
            return jsonify(responseMessage), 400; 

        # Else if all the fields are completed, execute the 
        # Block of code below 
        else: 
            # Getting the time 
            createdAt = datetime.now().strftime("%Y-%m-%d %H:%M:%S")

            # Checking to see if the user is already registered on the database 
            userData = db.getUserDataForRegistration(
                email=email
            )

            # Checking if the userdata exists 
            if userData.get("exists"):
                # Build a response message 
                responseMessage = {
                    "status": "error", 
                    "message": "User already exists on the database.", 
                    "statusCode": 301
                }

                # Sending the response message 
                return jsonify(responseMessage), 301; 


            # Else hash the password and save the user on the database 
            else: 
                # Hasing the user password 
                password = bytes(password.encode("utf-8"))
                passwordHash = bcrypt.hashpw(password, bcrypt.gensalt(5))

                # Saving the user details into the database 
                responseMessage = db.insertNewUser(
                    fullname=fullname, 
                    email=email, 
                    password=passwordHash, 
                    createdAt=createdAt
                )

                # Returning the response message 
                return jsonify(responseMessage), responseMessage.get("statusCode")

    # Except exception as error 
    except Exception as error: 
        print(error); 
        
        # Building the error message 
        responseMessage = {
            "status": "error", 
            "message": "Server error encountered", 
            "statusCode": 500
        }

        # Sending the response message 
        return jsonify(responseMessage)
        
    