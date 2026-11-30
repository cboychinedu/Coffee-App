#!/usr/bin/env python3 

# Importing the necessary modules 
import re
import os 
import jwt 
import json 
import bcrypt
import datetime 
from flask import jsonify, request, Blueprint

# Creating the register blueprint route 
register = Blueprint("register", __name__)

# Creating the root route for the register 
@register.route("/", methods=["POST"])
def registerPage():
    pass 