package com.ahmed.todo_app.core.usecase

import com.ahmed.todo_app.core.repository.NoteRepository

class GetNote(private val noteRepository: NoteRepository) {
    suspend operator fun invoke(id : Long) = noteRepository.getNote(id)
}