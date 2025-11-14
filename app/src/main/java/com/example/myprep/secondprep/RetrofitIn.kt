package com.example.myprep.secondprep

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitIn {
    private val retrofit by lazy{
        Retrofit.Builder().baseUrl("https://jsonplaceholder.typicode.com/").addConverterFactory(
            GsonConverterFactory.create()).build()
    }
    val apiIn by lazy{
        retrofit.create(ApiInterface2::class.java)
    }
}