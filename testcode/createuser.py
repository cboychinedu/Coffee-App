# Importing the necessary modules 
import psycopg2

# Creating the connection 
conn = psycopg2.connect(
        host="localhost", dbname="postgres", 
        password="", port=5432
)

# Creating the cursor 
cursor = conn.cursor()

# Executing a statement
cursor.execute("""
    CREATE TABLE IF NOT EXISTS coffeeUsers (
        id INT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
        fullname TEXT NOT NULL,
        email TEXT UNIQUE NOT NULL,
        password TEXT NOT NULL,
        created_at TEXT NOT NULL
    );
""")

# Commiting the connections 
conn.commit() 
cursor.close() 
conn.close() 