package com.example.coffeshop.dashboard

// Importing the necessary modules
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.coffeshop.R
import com.example.coffeshop.auth.TokenManager
import com.example.coffeshop.login.LoginActivity

// Creating the dashboard activity class
class DashboardActivity : AppCompatActivity() {
    // Creating a function for logging out the user
    private fun logoutUser() {
        // Remove the stored JWT token
        TokenManager(this).clearToken();

        // Navigate the User to the LoginActivity
        val intent = Intent(this, LoginActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }

        // Start the activity
        startActivity(intent)
        finish()
    }

    // Overriding the function called on create
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_dashboard)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Getting the logout button
        val logoutButton = findViewById<Button>(R.id.logoutButton);

        // Setting the onclick listener to log out the user
        logoutButton.setOnClickListener {
            // Calling the logout user function
            logoutUser();
        }
    }
}