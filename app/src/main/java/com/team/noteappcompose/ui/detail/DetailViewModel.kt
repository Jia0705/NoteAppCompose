package com.team.noteappcompose.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.team.noteappcompose.data.model.Note
import com.team.noteappcompose.data.repo.NoteRepo
import com.team.noteappcompose.ui.utils.LoadingManager
import com.team.noteappcompose.ui.utils.SnackbarController
import com.team.noteappcompose.ui.utils.SnackbarEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    private val repo: NoteRepo
) : ViewModel() {

    private val noteId = savedStateHandle.get<String>("noteId")!!
    private val _note = MutableStateFlow<Note?>(null)
    val note = _note.asStateFlow()

    init {
        getNote(noteId)
    }

    private fun getNote(id: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                LoadingManager.show()
                val data = repo.getNoteById(id)
                _note.value = data
            } catch (_: Exception) {
                viewModelScope.launch(Dispatchers.Main) {
                    SnackbarController.sendEvent(
                        SnackbarEvent("Failed to load note")
                    )
                }
            } finally {
                LoadingManager.hide()
            }
        }
    }

    fun refreshNote() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                LoadingManager.show()
                val data = repo.getNoteById(noteId)
                _note.value = data
            } catch (_: Exception) {
                viewModelScope.launch(Dispatchers.Main) {
                    SnackbarController.sendEvent(
                        SnackbarEvent("Failed to load note")
                    )
                }
                _note.value = null
            } finally {
                LoadingManager.hide()
            }
        }
    }
}
