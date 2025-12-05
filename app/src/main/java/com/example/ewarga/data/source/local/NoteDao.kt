package com.example.ewarga.data.source.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.ewarga.data.model.Note

@Dao
interface NoteDao {
    // suspend / async
    // Create
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(note: Note)

    // Read
    @Query("Select * From notes")
    fun getAll(): LiveData<List<Note>>
    @Query("SELECT * FROM notes WHERE id IN (:ids)")
    fun loadAllByIds(ids: IntArray): List<Note>
    @Query("SELECT * FROM notes WHERE title LIKE :title")
    fun findByTitle(title: String): Note

    // Update
    @Update
    suspend fun update(note: Note)

    // Delete
    @Delete
    suspend fun delete(note: Note)
}