package com.team.noteappcompose.data.repo

import com.team.noteappcompose.data.model.Note
import kotlinx.coroutines.flow.Flow

interface NoteRepo {
    suspend fun getAllNotesFlow(): Flow<List<Note>>
    suspend fun getAllNotes(): List<Note>
    suspend fun getNoteById(id: String): Note?
    suspend fun addNote(note: Note)
    suspend fun delete(id: String)
    suspend fun update(id: String, note: Note)

    companion object {
        private var instance: NoteRepo? = null

        fun getInstance(): NoteRepo {
            if(instance == null){
                instance = NoteRepoRealImpl()
            }
            return instance!!
        }
    }
}