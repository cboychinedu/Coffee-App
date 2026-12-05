# Importing the necessary modules 
import jwt 
import os 
from functools import wraps
from database.connect import db
from flask import request, jsonify

# Getting the secret key 
secretKey = os.environ.get("secretKey")

# Creating the token decorator 
def tokenRequired(f): 
    @wraps(f)
    # Creating the decorated function which acts as the middleware 
    def decorated(*args, **kwargs): 
        # Get the token from the headers 
        usersToken = request.headers.get("usersToken")

        # Checking if the token exits 
        if not usersToken: 
            # Build the error response message 
            responseMessage = {
                "status": "error", 
                "message": "User token is missing.", 
                "statusCode": 401
            }

            # Sending the response message 
            return jsonify(responseMessage), 401; 

        # Validate and decode the token 
        try: 
            # Decode the token 
            decodedToken = jwt.decode(
                usersToken, 
                secretKey, 
                algorithms=["HS256"]
            )

            # Getting the email address 
            email = decodedToken.get("email")

        # On expired json web toke 
        except jwt.ExpiredSignatureError: 
            # Build the error response message 
            responseMessage = {
                "status": "error", 
                "message": "Token has expired.", 
                "statusCode": 401
            }

            # Sending the response message 
            return jsonify(responseMessage), 401; 

        # On invalid jwt token 
        except jwt.InvalidTokenError: 
            # Build the error response message 
            responseMessage = {
                "status": "error", 
                "message": "Invalid token.", 
                "statusCode": 401
            }

            # Sending the response message 
            return jsonify(responseMessage), 401; 

        # If the email is not found 
        if not email: 
            # Build the error response message 
            responseMessage = {
                "status": "error", 
                "message": "Invalid token payload.", 
                "statusCode": 401
            }

            # Returning the response message 
            return jsonify(responseMessage), 401; 

        # Verify that the user still exists in Postgresql 
        userLookup = db.getUserByEmail(
            email=email
        )

        # If the user lookup exists 
        if userLookup.get("exists"): 
            # User exists -> proceed to the next route 
            # Execute the actual route function, passing the email as an argument 
            return f(email, *args, **kwargs)

        # if the connection is false or an error occurred, return 500
        elif userLookup.get("connection") is False or userLookup.get("statusCode") == 500: 
            # Build the response message 
            responseMessage = {
                "status": "error", 
                "message": "Error connecting to the server.", 
                "statusCode": 500
            }

            # Sending the response message 
            return jsonify(responseMessage), 500; 

        # User was deleted or not found in the database 
        else: 
            # Build the response message 
            responseMessage = {
                "status": "error", 
                "message": "User account no longer exists.", 
                "statusCode": 401
            }

            # Sending the response message 
            return jsonify(responseMessage), 401; 

    # Return the decorated function 
    return decorated 