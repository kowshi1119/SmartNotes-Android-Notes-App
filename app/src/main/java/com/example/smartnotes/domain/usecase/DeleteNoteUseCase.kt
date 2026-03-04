// File: app/src/main/java/com/example/smartnotes/domain/usecase/DeleteNoteUseCase.kt
package com.example.smartnotes.domain.usecase

import com.example.smartnotes.data.repository.NoteRepository
import com.example.smartnotes.domain.model.Note
import javax.inject.Inject

class DeleteNoteUseCase @Inject constructor(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(note: Note) {
        repository.delete(note)
    }
}
