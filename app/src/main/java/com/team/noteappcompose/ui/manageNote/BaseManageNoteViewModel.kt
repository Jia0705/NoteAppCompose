package com.team.noteappcompose.ui.manageNote

import androidx.lifecycle.ViewModel
import com.team.noteappcompose.data.model.Note
import com.team.noteappcompose.ui.utils.SnackbarController
import com.team.noteappcompose.ui.utils.SnackbarEvent
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.runBlocking

open class BaseManageNoteViewModel : ViewModel() {
    protected val _finish = MutableSharedFlow<Unit>()
    val finish = _finish.asSharedFlow()

    fun validateNote(note: Note): Boolean {

        if (note.title.isBlank()) {
            runBlocking {
                SnackbarController.sendEvent(SnackbarEvent("Title cannot be empty"))
            }
            return false
        }

        if (note.desc.isBlank()) {
            runBlocking {
                SnackbarController.sendEvent(SnackbarEvent("Description cannot be empty"))
            }
            return false
        }
        return true
    }
}
