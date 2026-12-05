package com.example.coffeshop.register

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
import com.example.coffeshop.login.LoginActivity
import com.example.coffeshop.requests.RegisterApiClient
import com.example.coffeshop.requests.RegisterRequest
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch
import org.json.JSONObject

// Creating the login activity class
class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                navigateToHome()
            }
        })

        val registerBtn = findViewById<MaterialButton>(R.id.registerButtonRegister)
        val loginBtn = findViewById<MaterialButton>(R.id.loginButtonRegister)
        val fullNameInput = findViewById<TextInputEditText>(R.id.fullNameInput)
        val emailInput = findViewById<TextInputEditText>(R.id.emailInput)
        val passwordInput = findViewById<TextInputEditText>(R.id.passwordInput)

        loginBtn.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        registerBtn.setOnClickListener {
            val fullName = fullNameInput.text?.toString()?.trim().orEmpty()
            val email = emailInput.text?.toString()?.trim().orEmpty()
            val password = passwordInput.text?.toString().orEmpty()

            if (fullName.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            registerUser(registerBtn, RegisterRequest(fullName, email, password))
        }
    }

    private fun registerUser(registerBtn: MaterialButton, request: RegisterRequest) {
        lifecycleScope.launch {
            registerBtn.isEnabled = false
            try {
                val response = RegisterApiClient.authApi.registerUser(request)
                if (response.isSuccessful) {
                    Toast.makeText(
                        this@RegisterActivity,
                        response.body()?.message ?: "Account created!",
                        Toast.LENGTH_SHORT
                    ).show()
                    startActivity(Intent(this@RegisterActivity, LoginActivity::class.java))
                    finish()
                } else {
                    //
                    val rawError = response.errorBody()?.string();
                    val errorMsg = try {
                        JSONObject(rawError ?: "").optString("message").ifBlank { null }
                    } catch (_: Exception) {
                        null
                    } ?: "HTTP ${response.code()}"
                    Toast.makeText(
                        this@RegisterActivity,
                        "Registration failed (${errorMsg})",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@RegisterActivity,
                    "Network error: ${e.localizedMessage ?: "Try again"}",
                    Toast.LENGTH_SHORT
                ).show()
            } finally {
                registerBtn.isEnabled = true
            }
        }
    }

    private fun navigateToHome() {
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        startActivity(intent)
        finish()
    }
}