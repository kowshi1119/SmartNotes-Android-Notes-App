package com.example.smartnotes.di

import android.content.Context
import androidx.room.Room
import com.example.smartnotes.data.local.NoteDao
import com.example.smartnotes.data.local.SmartNotesDatabase
import com.example.smartnotes.data.repository.NoteRepository
import com.example.smartnotes.data.repository.NoteRepositoryImpl
import com.example.smartnotes.voice.VoiceToTextParser
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): SmartNotesDatabase =
        Room.databaseBuilder(
            context,
            SmartNotesDatabase::class.java,
            "smart_notes.db"
        ).fallbackToDestructiveMigration().build()

    @Provides
    fun provideNoteDao(database: SmartNotesDatabase): NoteDao = database.noteDao()

    @Provides
    @Singleton
    fun provideNoteRepository(noteDao: NoteDao): NoteRepository =
        NoteRepositoryImpl(noteDao)

    @Provides
    @Singleton
    fun provideVoiceToTextParser(@ApplicationContext context: Context): VoiceToTextParser =
        VoiceToTextParser(context)
}
