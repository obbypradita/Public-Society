package com.example.ewarga.ui.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ewarga.data.model.Product
import com.example.ewarga.data.model.User
import com.example.ewarga.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import retrofit2.Response
import javax.inject.Inject

//@HiltViewModel
class UserViewModel @Inject constructor(val userRepository: UserRepository): ViewModel() {
//    val users : Flow<List<User>> = userRepository.getUsers()
//
//    fun refreshUsers() {
//        viewModelScope.launch {
//            userRepository.refreshUsers()
//        }
//    }
}