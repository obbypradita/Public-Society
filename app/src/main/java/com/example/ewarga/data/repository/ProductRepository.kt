package com.example.ewarga.data.repository

import com.example.ewarga.data.model.Product
import com.example.ewarga.data.model.User
import kotlinx.coroutines.flow.Flow
import retrofit2.Response

interface ProductRepository {
    suspend fun getProducts() : Response<List<Product>>
}