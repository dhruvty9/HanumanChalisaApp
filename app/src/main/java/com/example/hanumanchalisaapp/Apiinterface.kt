package com.example.hanumanchalisaapp

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface Apiinterface {

    // Health check — confirms backend is running
    @GET("/")
    fun getStatus(): Call<StatusResponse>

    // Login / register user
    @POST("/login")
    fun login(@Body request: LoginRequest): Call<responseDataClass>
}

// Response model for the root endpoint
data class StatusResponse(
    val success: Boolean,
    val message: String
)
