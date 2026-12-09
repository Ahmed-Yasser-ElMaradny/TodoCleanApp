package com.ahmed.todo_app.core.repository

import com.ahmed.todo_app.core.data.Note

class NoteRepository(private val dataSource: NoteDataSource) {
    suspend fun addNote(note: Note) = dataSource.addNote(note)
    suspend fun getNote(id : Long) = dataSource.getNote(id)
    suspend fun getAll() = dataSource.getAllNotes()
    suspend fun removeNote(note: Note) = dataSource.removeNote(note)
}