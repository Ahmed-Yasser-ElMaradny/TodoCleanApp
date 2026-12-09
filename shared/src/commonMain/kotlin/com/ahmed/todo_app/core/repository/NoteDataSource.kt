package com.ahmed.todo_app.core.repository

import com.ahmed.todo_app.core.data.Note

interface NoteDataSource {
    suspend fun addNote(note: Note)
    suspend fun getNote(id : Long)
    suspend fun getAllNotes()
    suspend fun removeNote(note : Note)
}