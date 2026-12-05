#!/usr/bin/env python3 

# Creating a class to handle if the user is on the database 
class UserVerifcation:
    # Creating a method to get the user by the email address 
    def getUserByEmail(self, email): 
        # Creating the sql statement 
        sqlStatement = """
            SELECT id, fullname, email, created_at FROM coffeeUsers WHERE email = %s;
        """

        # Using try catch block to make the connection to the database 
        try: 
            # Checking if the database is connected 
            if self.cursor: 
                # Execute the sql statement 
                self.cursor.execute(sqlStatement, (email,))

                # Fetch just one data 
                userData = self.cursor.fetchone()

                # Checking if the user data is not empty 
                if (userData): 
                    # If the user data is not empty, execute the block of code below 
                    responseData = {
                        "status": "success", 
                        "exists": True, 
                        "message": "User data found.", 
                        "userData": userData
                    }

                    # Returning the user data 
                    return responseData

                # If the user data is empty, execute the block of code below 
                else: 
                    # Create the response data 
                    responseData = {
                        "status": "error", 
                        "exists": False, 
                        "message": "User data not found."
                    }

                    # Returning the response data 
                    return responseData

            # Else if there is no connection 
            else: 
                # Creating the response data 
                responseData = {
                    "status": "error", 
                    "message": "Database not connected.", 
                    "connection": False 
                }

                # Sending the response data 
                return responseData
        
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