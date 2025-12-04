package com.team.noteappcompose.data.repo

import com.google.firebase.database.*
import com.team.noteappcompose.data.model.Note
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class NoteRepoRealImpl : NoteRepo {
    private val dbRef = FirebaseDatabase.getInstance().getReference("notes")

    // Real-time flow
    override suspend fun getAllNotesFlow(): Flow<List<Note>> = callbackFlow {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val notesList = mutableListOf<Note>()
                for (noteSnapshot in snapshot.children) {
                    val note = noteSnapshot.getValue(Note::class.java)
                    val id = noteSnapshot.key
                    if (note != null && id != null) {
                        notesList.add(note.copy(id = id))
                    }
                }
                trySend(notesList)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }

        dbRef.addValueEventListener(listener)

        awaitClose {
            dbRef.removeEventListener(listener)
        }
    }

    // Get all notes once
    override suspend fun getAllNotes(): List<Note> {
        val snapshot = dbRef.get().await()
        val list = mutableListOf<Note>()
        for (item in snapshot.children) {
            val note = item.getValue(Note::class.java)
            val id = item.key
            if (note != null && id != null) {
                list.add(note.copy(id = id))
            }
        }
        return list
    }

    // Get single note by ID
    override suspend fun getNoteById(id: String): Note? {
        val snapshot = dbRef.child(id).get().await()
        val note = snapshot.getValue(Note::class.java)
        return note?.copy(id = id)
    }

    // Add new note
    override suspend fun addNote(note: Note) {
        dbRef.push().setValue(note.toMap()).await()
    }

    // Delete note by ID
    override suspend fun delete(id: String) {
        if (id.isBlank()) return
        dbRef.child(id).removeValue().await()
    }

    // Update existing note
    override suspend fun update(id: String, note: Note) {
        if (id.isBlank()) return
        dbRef.child(id).updateChildren(note.toMap()).await()
    }
}
