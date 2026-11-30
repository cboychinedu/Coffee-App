#!/usr/bin/env python3 

# Importing the necessary modules 
import re
import os 
import jwt 
import json 
import bcrypt
import datetime 
from flask import jsonify, request, Blueprint

# Creating the login blueprint route 
login = Blueprint("login", __name__)

# Creating the root route for the login 
@login.route("/", methods=["POST"])
def loginPage():
    # Returning a basic welcome message 
    return jsonify({"Message": "Welcome to the login page!"}), 200; 