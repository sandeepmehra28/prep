package com.example.myprep.secondprep

import retrofit2.Call
import retrofit2.http.GET

interface ApiInterface2 {
    @GET("/users")
    fun getData() : Call<responseDC>
}