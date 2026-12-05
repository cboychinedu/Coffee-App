package com.example.coffeshop.requests

// Importing the necessary modules
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST


data class RegisterRequest(
    val fullname: String,
    val email: String,
    val password: String
)

data class RegisterResponse(
    val message: String? = null,
    val status: String? = null,
    val statusCode: Int? = null
)

//
interface  AuthApiService {
    @POST("auth/register")
    suspend fun registerUser(@Body request: RegisterRequest): Response<RegisterResponse>
}

//
object ApiClient {
    //
    private const val baseUrl = "http://172.20.10.4:3001"

    //
    val authApi: AuthApiService by lazy {
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(AuthApiService::class.java)
    }
}