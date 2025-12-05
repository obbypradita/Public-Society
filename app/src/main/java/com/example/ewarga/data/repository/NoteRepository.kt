package com.example.ewarga.data.repository

import com.example.ewarga.data.source.local.NoteDao
import com.example.ewarga.data.model.Note
import javax.inject.Inject

class NoteRepository @Inject constructor(val noteDao: NoteDao) {
    fun getAll() = noteDao.getAll()

    suspend fun insert(note: Note) = noteDao.insert(note)

    suspend fun update(note: Note) = noteDao.update(note)

    suspend fun delete(note: Note) = noteDao.delete(note)
}