package com.team.noteappcompose.ui.manageNote

import androidx.lifecycle.viewModelScope
import com.team.noteappcompose.data.model.Note
import com.team.noteappcompose.data.repo.NoteRepo
import com.team.noteappcompose.ui.utils.SnackbarController
import com.team.noteappcompose.ui.utils.SnackbarEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddNoteViewModel @Inject constructor(
    private val repo: NoteRepo
) : BaseManageNoteViewModel() {

    fun addNote(note: Note) {
        if (!validateNote(note)) return

        viewModelScope.launch(Dispatchers.IO) {
            try {
                repo.addNote(note)
                _finish.emit(Unit)
            } catch (e: Exception) {
                viewModelScope.launch(Dispatchers.Main) {
                    SnackbarController.sendEvent(
                        SnackbarEvent("Failed to add note")
                    )
                }
            }
        }
    }
}
