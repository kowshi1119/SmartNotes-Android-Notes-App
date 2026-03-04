// File: app/src/main/java/com/example/smartnotes/domain/usecase/GetNoteByIdUseCase.kt
package com.example.smartnotes.domain.usecase

import com.example.smartnotes.data.repository.NoteRepository
import com.example.smartnotes.domain.model.Note
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetNoteByIdUseCase @Inject constructor(
    private val repository: NoteRepository
) {
    operator fun invoke(id: Long): Flow<Note?> {
        return repository.getNoteById(id)
    }
}
