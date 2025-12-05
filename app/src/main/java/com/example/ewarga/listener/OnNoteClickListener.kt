package com.example.ewarga.listener

import com.example.ewarga.data.model.Note

interface OnNoteClickListener {
    fun onDelete(note: Note)
}