#!/usr/bin/env python3 

# Importing the necessary modules 
import os 
import psycopg2
from psycopg2.extras import RealDictCursor
from .auth.login.loginDb import LoginDatabase
from .auth.register.registerDb import RegisterDatabase
from .userVerification.userVerification import UserVerifcation

# Creating a class for handling the database connections 
class DataBaseConnection(
        RegisterDatabase, LoginDatabase, 
        UserVerifcation
    ):
    # Initializing the class 
    def __init__(self):
        # Setting the necessary configurations 
        self.host = os.getenv("dataBaseHost", "localhost")
        self.port = os.getenv("dataBasePort", 5432) 
        self.dbName = os.getenv("dataBaseName", "postgres")
        self.password = os.getenv("dataBasePassword")

        # Setting the connection and cursor values 
        self.conn = None 
        self.cursor = None 

        # Using try except block to connect to the database 
        try: 
            # Making the connection tot he postgresql database 
            self.conn = psycopg2.connect(
                host=self.host, 
                dbname=self.dbName, 
                password=self.password, 
                port=self.port 
            )

            # Creating the cursor object 
            self.cursor = self.conn.cursor(cursor_factory=RealDictCursor)

        # Except exception as error, execute the block of code below 
        except Exception as error: 
            # Displaying the error and close the connection 
            print(f"[Error]: {error}")

            # Closing up the connection 
            self.close() 

    # Creating a method for closing the connection to the database 
    def close(self): 
        # Check if the cursor is active 
        if self.cursor and self.conn: 
            # Closing the connection 
            self.cursor.close() 
            self.conn.close() 


# Creating an instance of the database class 
db = DataBaseConnection()