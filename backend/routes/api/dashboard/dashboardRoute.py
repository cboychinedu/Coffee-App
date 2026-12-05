#!/usr/bin/env python3 

# Importing the necessary modules 
from flask import jsonify, request, Blueprint
from middlewares.usersTokenVerification.tokenVerification import tokenRequired

# Creating the dashboard route 
dashboard = Blueprint("dashboard", __name__)

# /api/dashboard
# Creating the root route for the dashboard 
@dashboard.route("/", methods=["POST"])
@tokenRequired
def dashboardHome(email): 

    return jsonify({
        "message": "hello",
        "email": email,  
        "statusCode": 200
    }), 200