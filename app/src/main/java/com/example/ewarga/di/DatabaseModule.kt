package com.example.ewarga.di

import android.content.Context
import androidx.room.Room
import com.example.ewarga.data.AppDatabase
import com.example.ewarga.data.model.Note
import com.example.ewarga.data.source.local.NoteDao
import com.example.ewarga.data.source.local.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import kotlin.jvm.java

@Module
@InstallIn(SingletonComponent::class) /** Modul ini dibuat 1x ketika aplikasi dibuka **/
class DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context) = Room.databaseBuilder(
        context, AppDatabase::class.java, "local-database"
    ).build()

    @Provides
    @Singleton
    fun provideNoteDao(db: AppDatabase): NoteDao = db.noteDao()

    @Provides
    @Singleton
    fun provideUserImplDao(db: AppDatabase): UserDao = db.userDao()

}