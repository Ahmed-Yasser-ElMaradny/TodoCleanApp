package com.ahmed.todo_app.core.usecase

import com.ahmed.todo_app.core.repository.NoteRepository

class GetAllNotes(private val noteRepository: NoteRepository) {
    suspend operator fun invoke() = noteRepository.getAll()
}