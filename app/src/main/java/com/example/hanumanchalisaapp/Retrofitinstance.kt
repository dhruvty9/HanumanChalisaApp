package com.example.hanumanchalisaapp
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.getValue
import kotlin.lazy
import retrofit2.Retrofit

object Retrofitinstance {
    private val retrofit by lazy{
        Retrofit.Builder()
            .baseUrl("https://wordcount-backend-85mf.onrender.com/")
            .addConverterFactory(GsonConverterFactory.create()).build()
    }
    val apiinterface by lazy{
        retrofit.create(Apiinterface::class.java)

    }
}