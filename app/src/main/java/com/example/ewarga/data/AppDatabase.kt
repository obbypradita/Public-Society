package com.example.ewarga.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.ewarga.data.source.local.NoteDao
import com.example.ewarga.data.model.Note
import com.example.ewarga.data.model.User
import com.example.ewarga.data.source.local.UserDao

@Database(entities = [Note::class, User::class], version = 1, exportSchema = false)
abstract class AppDatabase: RoomDatabase() {
    abstract fun noteDao(): NoteDao
    abstract fun userDao(): UserDao
}
