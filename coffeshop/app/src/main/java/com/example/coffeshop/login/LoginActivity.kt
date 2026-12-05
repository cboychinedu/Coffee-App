package com.example.coffeshop.login

// Importing the necessary modules
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.coffeshop.main.MainActivity
import com.example.coffeshop.R
import com.example.coffeshop.register.RegisterActivity
import com.example.coffeshop.requests.LoginApiClient
import com.example.coffeshop.requests.LoginRequest
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch
import org.json.JSONObject
import com.example.coffeshop.auth.TokenManager
import com.example.coffeshop.dashboard.DashboardActivity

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

    // Creating a function for navigating to the dashboard page
    private fun navigateToDashboard() {
        // Creating the intent object
        val intent = Intent(this, DashboardActivity::class.java).apply{
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }

        // Navigate the user to the dashboard page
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
        val emailInput = findViewById<TextInputEditText>(R.id.emailInput);
        val passwordInput = findViewById<TextInputEditText>(R.id.passwordInput);

        // Adding event listener for the register button
        registerBtn.setOnClickListener {
            // Redirect the user to the register page
            startActivity(Intent(this, RegisterActivity::class.java));
        }

        // Adding event listener for the login button
        loginBtn.setOnClickListener {
            val email = emailInput.text?.toString()?.trim().orEmpty();
            val password = passwordInput.text?.toString()?.trim().orEmpty();

            // Checking if the email is not filled
            if (email.isEmpty()) {
                // Show the alert message
                Toast.makeText(this, "Email address missing", Toast.LENGTH_LONG).show();
                return@setOnClickListener;
            }

            // Checking the password filed
            else if (password.isEmpty()) {
                // Show the alert message
                Toast.makeText(this, "Password field is missing", Toast.LENGTH_LONG).show();
                return@setOnClickListener;
            }

            // If all fields were filed, call the login function to send it to the backend
            else {
                // Send the data to the backend
                loginUser(loginBtn, LoginRequest(email, password))
            }
        }
    }

    // Creating a function for logging the user
    private fun loginUser(loginBtn: MaterialButton, request: LoginRequest) {
        // Life cycle scope
        lifecycleScope.launch {
            loginBtn.isEnabled = false;
            // Using try catch block
            try {
                // Getting the response
                val response = LoginApiClient.LoginAuthApi.loginUser(request);

                // if the response is successful
                if (response.isSuccessful) {
                    // Getting the body of the request
                    val body = response.body()
                    val token = body?.token

                    // Checking the token value
                    if (!token.isNullOrBlank()) {
                        // Call the token manager
                        TokenManager(this@LoginActivity).saveToken(token);
                    }

                    // Displaying the result
                    Toast.makeText(
                        this@LoginActivity,
                        response.body()?.message ?: "User logged into the application",
                        Toast.LENGTH_LONG
                    ).show();

                    // Navigate to the dashboard page
                    navigateToDashboard();
                }

                // Else, execute the block of code below
                else {
                    // Get the raw error message
                    val rawError = response.errorBody()?.string();
                    val errorMessage = try {
                        JSONObject(rawError ?: "").optString("message").ifBlank { null }
                    } catch (_: Exception) {
                        null
                    } ?: "HTTP ${response.code()}";

                    // Display the error message
                    Toast.makeText(
                        this@LoginActivity,
                        "Login failed (${errorMessage})",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
            // Catch the error message
            catch(e: Exception) {
                Toast.makeText(
                    this@LoginActivity,
                    "Network error: ${e.localizedMessage ?: "Try again"}",
                    Toast.LENGTH_LONG
                ).show()
            }

            // Finally enable the login button
            finally {
                loginBtn.isEnabled = true;
            }
        }
    }
}