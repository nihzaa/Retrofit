package com.example.retrofit.network

import com.example.retrofit.model.ResponeUser
import retrofit2.Call
import retrofit2.http.*


interface ApiService {
    @GET("api/users")
    fun getListUsers(@Query("page") page: String): Call<ResponeUser>
}