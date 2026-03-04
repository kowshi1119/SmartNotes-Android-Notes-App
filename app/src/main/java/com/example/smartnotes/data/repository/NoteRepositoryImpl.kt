package com.example.smartnotes.data.repository

import com.example.smartnotes.data.local.NoteDao
import com.example.smartnotes.data.local.NoteEntity
import com.example.smartnotes.domain.model.Note
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class NoteRepositoryImpl @Inject constructor(
    private val noteDao: NoteDao
) : NoteRepository {

    override fun getNotes(): Flow<List<Note>> =
        noteDao.getAllNotes().map { entities -> entities.map { it.toDomain() } }

    override fun getNoteById(id: Long): Flow<Note?> =
        noteDao.getNoteById(id).map { it?.toDomain() }

    override suspend fun insert(note: Note) {
        noteDao.insert(note.toEntity())
    }

    override suspend fun update(note: Note) {
        noteDao.update(note.toEntity())
    }

    override suspend fun delete(note: Note) {
        noteDao.delete(note.toEntity())
    }
}

// Mapping extensions
private fun NoteEntity.toDomain(): Note =
    Note(id = id, title = title, description = description, createdAt = createdAt, isPinned = isPinned)

private fun Note.toEntity(): NoteEntity =
    NoteEntity(id = id ?: 0L, title = title, description = description, createdAt = createdAt, isPinned = isPinned)
