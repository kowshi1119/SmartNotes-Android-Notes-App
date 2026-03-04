package com.example.smartnotes.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [NoteEntity::class], version = 2, exportSchema = false)
abstract class SmartNotesDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
}
