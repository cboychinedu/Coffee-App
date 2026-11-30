package com.example.coffeshop

// Importing the necessary modules 
import android.os.Bundle
import android.content.Intent
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// Creating the main activity
class MainActivity : AppCompatActivity() {
    // Overriding the on create method
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Getting both the register button and the login button
        val registerBtn = findViewById<Button>(R.id.goToRegisterButton);
        val loginBtn = findViewById<Button>(R.id.goToLoginButton);

        // Adding event listener for the register button
        registerBtn.setOnClickListener {
            // Redirect the user to the register page
            startActivity(Intent(this, RegisterActivity::class.java));
        }

        // Adding event listener for the login button
        loginBtn.setOnClickListener {
            // Redirect the user to the login page
            startActivity(Intent(this, LoginActivity::class.java));
        }
    }
}