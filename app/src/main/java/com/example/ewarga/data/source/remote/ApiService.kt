package com.example.ewarga.data.source.remote

import com.example.ewarga.data.model.Product
import com.example.ewarga.data.model.User
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Url

interface ApiService {
    @GET
    fun getProducts(@Url url: String): Response<List<Product>>

    @GET
    suspend fun getUsers(@Url url: String): List<User>
}