package com.team.noteappcompose.ui.home

import androidx.lifecycle.viewModelScope
import com.team.noteappcompose.data.model.Note
import com.team.noteappcompose.data.repo.NoteRepo
import com.team.noteappcompose.ui.base.BaseViewModel
import com.team.noteappcompose.ui.utils.SnackbarController
import com.team.noteappcompose.ui.utils.SnackbarEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repo: NoteRepo
) : BaseViewModel() {

    private val _notes = MutableStateFlow(emptyList<Note>())
    val notes = _notes.asStateFlow()

    init {
        getNotes()
    }

    private fun getNotes() {
        viewModelScope.launch {
            repo.getAllNotesFlow().collectLatest {
                _notes.value = it
            }
        }
    }

    fun deleteNote(id: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                repo.delete(id)
            } catch (e: Exception) {
                viewModelScope.launch(Dispatchers.Main) {
                    SnackbarController.sendEvent(
                        SnackbarEvent("Failed to delete note")
                    )
                }
            }
        }
    }
}
