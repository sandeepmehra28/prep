package com.example.myprep

import android.telecom.Call
import retrofit2.http.GET

interface ApiInterface {

    @GET("/users")
    fun getData(): retrofit2.Call<responseDataClass>
}