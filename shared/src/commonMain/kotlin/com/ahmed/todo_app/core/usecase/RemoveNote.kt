package com.ahmed.todo_app.core.usecase

import com.ahmed.todo_app.core.data.Note
import com.ahmed.todo_app.core.repository.NoteRepository

class RemoveNote(private val noteRepository: NoteRepository) {
    suspend operator fun invoke (note : Note) = noteRepository.removeNote(note)
}