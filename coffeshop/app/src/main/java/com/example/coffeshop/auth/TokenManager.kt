package com.example.coffeshop.auth

// Importing the necessary modules
import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

// Creating a class called token manager
class TokenManager(context: Context) {
    // Creating a master key
    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    // Creating the prefs data
    private val prefs = EncryptedSharedPreferences.create(
        context,
        "auth_prefs",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    // Creating a function for saving the token
    fun saveToken(token: String) {
        // Saving the token
        prefs.edit().putString(KEY_JWT_TOKEN, token).apply()
    }

    // Get the token value
    fun getToken(): String? = prefs.getString(KEY_JWT_TOKEN, null);

    // Clear the token
    fun clearToken() {
        prefs.edit().remove(KEY_JWT_TOKEN).apply()
    }

    //
    companion object {
        private const val KEY_JWT_TOKEN = "jwt_token";
    }
}