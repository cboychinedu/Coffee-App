#!/usr/bin/env python3 

# Importing the necessary modules 
from flask import Blueprint
from .dashboard.dashboardRoute import dashboard

# Setting the api blueprint route 
api = Blueprint("api", __name__)

# Register the api blueprints 
api.register_blueprint(dashboard, url_prefix="/dashboard")