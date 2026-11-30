package com.example.coffeshop

// Importing the necessary modules
import android.content.Intent
import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton

// Creating the login activity class
class LoginActivity : AppCompatActivity() {
    // Creating a function for navigating to the home page
    private fun navigateToHome() {
        // Creating the intent object
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }

        // Navigate the user to the home page
        startActivity(intent)
        finish()
    }

    // Overriding the on create method
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // On back button press, navigate the user to the home page
        onBackPressedDispatcher.addCallback(this, object: OnBackPressedCallback(true){
            override fun handleOnBackPressed() {
                // Call the navigate home function
                navigateToHome();
            }
        })

        // Getting both the register button and the login button
        val registerBtn = findViewById<MaterialButton>(R.id.registerButtonLogin);
        val loginBtn = findViewById<MaterialButton>(R.id.loginButtonLogin);

        // Adding event listener for the register button
        registerBtn.setOnClickListener {
            // Redirect the user to the register page
            startActivity(Intent(this, RegisterActivity::class.java));
        }

    }
}