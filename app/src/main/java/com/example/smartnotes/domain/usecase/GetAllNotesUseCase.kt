// File: app/src/main/java/com/example/smartnotes/domain/usecase/GetAllNotesUseCase.kt
package com.example.smartnotes.domain.usecase

import com.example.smartnotes.data.repository.NoteRepository
import com.example.smartnotes.domain.model.Note
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllNotesUseCase @Inject constructor(
    private val repository: NoteRepository
) {
    operator fun invoke(): Flow<List<Note>> {
        return repository.getNotes()
    }
}
