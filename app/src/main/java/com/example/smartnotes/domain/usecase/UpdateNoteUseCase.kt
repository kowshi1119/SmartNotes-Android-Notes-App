// File: app/src/main/java/com/example/smartnotes/domain/usecase/UpdateNoteUseCase.kt
package com.example.smartnotes.domain.usecase

import com.example.smartnotes.data.repository.NoteRepository
import com.example.smartnotes.domain.model.Note
import javax.inject.Inject

class UpdateNoteUseCase @Inject constructor(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(note: Note) {
        repository.update(note)
    }
}
