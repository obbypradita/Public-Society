package com.example.ewarga.di

import com.example.ewarga.data.repository.ProductRepository
import com.example.ewarga.data.repository.ProductRepositoryImpl
import com.example.ewarga.data.repository.UserRepository
import com.example.ewarga.data.repository.UserRepositoryImpl
import com.example.ewarga.data.source.local.UserDao
import com.example.ewarga.data.source.remote.ApiService
import com.example.ewarga.ui.viewmodel.UserViewModel
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

//    @Provides
//    @Singleton
//    fun provideUserRepository(
//        apiService: ApiService,
//        userDao: UserDao
//    ): UserRepository {
//        return UserRepositoryImpl(apiService, userDao)
//    }
//    @Provides
//    fun provideUserViewModel(userRepository: UserRepository) = UserViewModel(userRepository)

    @Provides
    @Singleton
    fun provideProductRepository(apiService : ApiService) : ProductRepository {
        return ProductRepositoryImpl(apiService)
    }
}