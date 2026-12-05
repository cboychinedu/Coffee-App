package com.example.coffeshop.requests

// Importing the necessary modules
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST

// Creating the class called login request
data class LoginRequest (
    val email: String,
    val password: String
)

// Creating a class for the response
data class LoginResponse(
    val message: String? = null,
    val status: String? = null,
    val token: String? = null,
    val statusCode: Int? = null
)

// Setting the interface called AuthApiService
interface LoginAuthApiService {
    @POST("auth/login")
    suspend fun loginUser(@Body request: LoginRequest): Response<LoginResponse>
}

// Creating the object ApiClient
object LoginApiClient {
    // Setting the base url
    private const val baseUrl = "http://172.20.10.4:3001";

    // Login Auth api
    val LoginAuthApi: LoginAuthApiService by lazy {
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(LoginAuthApiService::class.java)
    }
}