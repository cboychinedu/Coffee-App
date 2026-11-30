#!/usr/bin/env python3 

# Importing the necessary modules 
from flask import Blueprint
from .loginRoute.loginRoute import login 
from .registerRoute.registerRoute import register

# Getting the auth blueprint route 
auth = Blueprint("auth", __name__)

# Register the auth blueprint 
auth.register_blueprint(login, url_prefix="/login")
auth.register_blueprint(register, url_prefix="/register")