package com.example.ewarga.data.repository

import com.example.ewarga.data.model.User
import com.example.ewarga.data.source.local.UserDao
import com.example.ewarga.data.source.remote.ApiService
import com.example.ewarga.data.source.remote.RetrofitHelper
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val userDao: UserDao
): UserRepository {
    override fun getUsers(): Flow<List<User>> = userDao.getUsers()

    override suspend fun refreshUsers() {
        val users = apiService.getUsers(RetrofitHelper.BASE_URL_USER + "/users")
        userDao.insertAll(users)
    }
}