package com.example.ewarga.data.repository

import androidx.lifecycle.MutableLiveData
import com.example.ewarga.data.source.remote.ApiResponse
import com.example.ewarga.data.source.remote.ApiService
import com.example.ewarga.data.model.Product
import com.example.ewarga.data.source.remote.RetrofitHelper
import kotlinx.coroutines.flow.Flow
import retrofit2.Response
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(val apiService: ApiService) : ProductRepository {
//    private val _currentProductLiveData = MutableLiveData<ApiResponse<Product>>()

//    fun getAll() = apiService.getAllProduct(RetrofitHelper.BASE_URL_PRODUCT + "/products")

    override suspend fun getProducts() : Response<List<Product>> {
        return apiService.getProducts(RetrofitHelper.BASE_URL_PRODUCT + "/products")
    }

//    override suspend fun getProducts() : Response<List<Product>> = apiService.getProducts(RetrofitHelper.BASE_URL_PRODUCT + "/products")
}