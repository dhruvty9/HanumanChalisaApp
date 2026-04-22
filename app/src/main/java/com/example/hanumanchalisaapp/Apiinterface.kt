package com.example.hanumanchalisaapp

import retrofit2.Call
import retrofit2.http.GET

interface Apiinterface {
    @GET("/")
    fun getData(): Call<String>
}