package com.team.noteappcompose.ui.manageNote

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.team.noteappcompose.data.model.Note
import com.team.noteappcompose.ui.utils.LoadingManager
import com.team.noteappcompose.ui.utils.setRefresh

@Composable
fun AddNoteScreen(
    navController: NavController
) {
    val viewModel: AddNoteViewModel = hiltViewModel()

    // Ensure loading is hidden when screen appears
    LaunchedEffect(Unit) {
        LoadingManager.hide()
        
        viewModel.finish.collect {
            setRefresh(navController)
            navController.popBackStack()
        }
    }

    BaseManageNote(
        screenTitle = "Add a new note",
        buttonTitle = "Add",
        title = "",
        desc = "",
        currentColor = "#F5F5F5",
        onClick = { title, desc, color ->
            viewModel.addNote(Note(title = title, desc = desc, color = color))
        }
    )
}
