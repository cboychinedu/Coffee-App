#!/usr/bin/env python3 

# Importing the necessary modules 
import os 
import psycopg2

# Creating a class to handle the register database 
class RegisterDatabase: 
    # Creating a method for inserting the new user 
    def insertNewUser(self, fullname, email, password, createdAt): 
        # Creating the sql statement 
        sqlStatement = """
            INSERT INTO coffeeUsers (fullname, email, password, created_at) VALUES (%s, %s, %s, %s);
        """ 

        # Using try except block to save the user's data into the database 
        try: 
            # Check if the cursor is active 
            if self.cursor: 
                # If the database is connected, execute the block of code 
                # Below 
                self.cursor.execute(sqlStatement, (fullname, email, password, createdAt))

                # Commit the changes to save the data 
                self.conn.commit()

                # Create a response message 
                responseMessage = {
                    "status": "success", 
                    "message": "User data registered on the database", 
                    "statusCode": 200
                }

                # Sending the response message 
                return responseMessage; 

            # Else if the cursor is not connected, execute the block of code below 
            else: 
                # Create a response message 
                responseMessage = {
                    "status": "error", 
                    "message": "Unable to save the data on the database", 
                    "statusCode": 404
                }

                # Sending the response message 
                return responseMessage; 
        
        # On error generated, execute the block of code below
        except Exception as error: 
            # Rollback in case of error to keep the database in 
            # a consistent state 
            if self.conn: 
                self.conn.rollback() 

            # Building the response message 
            responseMessage = {
                "status": "error", 
                "message": str(error), 
                "statusCode": 500
            }

            # Sending the respones message 
            return responseMessage; 

        
    # Creating a method to get the users data 
    def getUserDataForRegistration(self, email): 
        # Setting the sql statement 
        sqlStatement = """
           SELECT id, fullname, email, password FROM coffeeUsers WHERE email = %s; 
        """

        # Using try catch block to make the connection 
        try: 
            # Checking if the database is connected 
            if self.cursor:
                # Execute the search 
                self.cursor.execute(sqlStatement, (email,)) 

                # Fetch just one data 
                userData = self.cursor.fetchone()

                # Checking if the user data in not empty 
                if (userData): 
                    # if the user data is not empty, execute the block 
                    # of code below 
                    responseData = {
                        "status": "success", 
                        "exists": True, 
                        "message": "User data found", 
                        "userData": userData
                    }

                    # Returning the user data 
                    return responseData

                # If the user data is empty, execute the block of 
                # Code below 
                else: 
                    # Create a response message 
                    responseData = {
                        "status": "error", 
                        "exists": False, 
                        "message": "User data not found"
                    }

                    # Returning the response data 
                    return responseData

            # Else if there is no connection 
            else: 
                # Creating the response data 
                responseData = {
                    "status": "error", 
                    "message": "Database not connected", 
                    "connection": False
                }

                # Sending the response data 
                return responseData; 

        # On error generated, display the error message 
        except Exception as error: 
            # Rollback the changes 
            if self.conn: 
                self.conn.rollback()

            # Creating the response data 
            responseData = {
                "status": "error", 
                "message": str(error), 
                "connection": False
            }

            # Sending the error message 
            return responseData; 