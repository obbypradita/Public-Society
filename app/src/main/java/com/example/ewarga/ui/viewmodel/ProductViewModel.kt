package com.example.ewarga.ui.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ewarga.data.model.Product
import com.example.ewarga.data.repository.ProductRepositoryImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Response
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(val productRepository: ProductRepositoryImpl): ViewModel() {
    val productList : MutableLiveData<Response<List<Product>>> = MutableLiveData()

    fun getAll() = viewModelScope.launch(Dispatchers.IO) {
//        productRepository.getAll()
        productList.value = productRepository.getProducts()
    }
}