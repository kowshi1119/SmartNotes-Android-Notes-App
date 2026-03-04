package com.example.smartnotes.presentation.note

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smartnotes.domain.model.Note
import com.example.smartnotes.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddEditNoteViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getNoteByIdUseCase: GetNoteByIdUseCase,
    private val addNoteUseCase: AddNoteUseCase,
    private val updateNoteUseCase: UpdateNoteUseCase,
    private val deleteNoteUseCase: DeleteNoteUseCase
) : ViewModel() {

    data class NoteState(
        val id: Long? = null,
        val title: String = "",
        val description: String = "",
        val createdAt: Long = System.currentTimeMillis(),
        val isPinned: Boolean = false
    )

    private val noteId: Long = savedStateHandle.get<Long>("noteId") ?: -1L

    private val _state = MutableStateFlow(NoteState())
    val state: StateFlow<NoteState> get() = _state

    sealed class UiEvent {
        object NoteSaved : UiEvent()
        object NoteDeleted : UiEvent()
    }

    private val _eventFlow = MutableSharedFlow<UiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    init {
        if (noteId != -1L) {
            viewModelScope.launch {
                getNoteByIdUseCase(noteId).collect { note ->
                    note?.let {
                        _state.value = NoteState(
                            id = it.id,
                            title = it.title,
                            description = it.description,
                            createdAt = it.createdAt,
                            isPinned = it.isPinned
                        )
                    }
                }
            }
        } else {
            _state.value = _state.value.copy(
                createdAt = System.currentTimeMillis(),
                isPinned = false
            )
        }
    }

    fun onTitleChange(newTitle: String) {
        _state.value = _state.value.copy(title = newTitle)
    }

    fun onDescriptionChange(newDescription: String) {
        _state.value = _state.value.copy(description = newDescription)
    }

    fun saveNote() {
        viewModelScope.launch {
            val current = _state.value
            val note = Note(
                id = current.id,
                title = current.title.trim(),
                description = current.description.trim(),
                createdAt = current.createdAt,
                isPinned = current.isPinned
            )
            if (note.title.isNotEmpty() || note.description.isNotEmpty()) {
                if (note.id == null) {
                    addNoteUseCase(note)
                } else {
                    updateNoteUseCase(note)
                }
                _eventFlow.emit(UiEvent.NoteSaved)
            } else {
                _eventFlow.emit(UiEvent.NoteSaved)
            }
        }
    }

    fun deleteNote() {
        viewModelScope.launch {
            val current = _state.value
            current.id?.let { id ->
                deleteNoteUseCase(
                    Note(
                        id = id,
                        title = current.title,
                        description = current.description,
                        createdAt = current.createdAt,
                        isPinned = current.isPinned
                    )
                )
                _eventFlow.emit(UiEvent.NoteDeleted)
            }
        }
    }

    fun togglePinned() {
        _state.value = _state.value.copy(isPinned = !_state.value.isPinned)
    }
}
