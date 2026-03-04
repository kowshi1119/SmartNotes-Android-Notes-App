package com.example.smartnotes.domain.model

data class Note(
    val id: Long? = null,
    val title: String,
    val description: String,
    val createdAt: Long,
    val isPinned: Boolean = false
)
