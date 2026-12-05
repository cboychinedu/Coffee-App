package com.example.coffeshop.requests

// Importing the necessary modules
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST

// Creating the class called register request
data class RegisterRequest(
    val fullname: String,
    val email: String,
    val password: String
)

// Creating a class for the response
data class RegisterResponse(
    val message: String? = null,
    val status: String? = null,
    val statusCode: Int? = null
)

// Setting the interface called AuthApiService
interface  RegisterAuthApiService {
    @POST("auth/register")
    suspend fun registerUser(@Body request: RegisterRequest): Response<RegisterResponse>
}

// Creating the object ApiClient
object RegisterApiClient {
    // setting the base url
    private const val baseUrl = "http://172.20.10.4:3001";

    // Auth api
    val authApi: RegisterAuthApiService by lazy {
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(RegisterAuthApiService::class.java)
    }
}