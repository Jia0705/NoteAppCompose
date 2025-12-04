package com.team.noteappcompose.ui.manageNote

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.team.noteappcompose.ui.utils.setRefresh

@Composable
fun UpdateNoteScreen(
    navController: NavController
) {
    val viewModel: UpdateNoteViewModel = hiltViewModel()

    LaunchedEffect(Unit) {
        viewModel.finish.collect {
            setRefresh(navController)
            navController.popBackStack()
        }
    }

    val note = viewModel.note.collectAsStateWithLifecycle().value

    if (note != null) {
        BaseManageNoteWithDelete(
            screenTitle = "Update Note",
            title = note.title,
            desc = note.desc,
            currentColor = note.color,
            onUpdate = { title, desc, color ->
                viewModel.updateNote(title, desc, color)
            },
            onDelete = {
                viewModel.deleteNote()
            }
        )
    }
}

@Composable
fun BaseManageNoteWithDelete(
    screenTitle: String,
    title: String,
    desc: String,
    currentColor: String,
    onUpdate: (String, String, String) -> Unit,
    onDelete: () -> Unit
) {
    var showDeleteConfirmation by remember { mutableStateOf(false) }

    BaseManageNote(
        screenTitle = screenTitle,
        buttonTitle = "Actions",
        title = title,
        desc = desc,
        currentColor = currentColor,
        onClick = { _, _, _ -> },
        customButtons = { updatedTitle, updatedDesc, updatedColor ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = { onUpdate(updatedTitle, updatedDesc, updatedColor) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Text("Update")
                }

                Button(
                    onClick = { showDeleteConfirmation = true },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red
                    )
                ) {
                    Text("Delete")
                }
            }
        }
    )

    // Delete confirmation
    if (showDeleteConfirmation) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showDeleteConfirmation = false },
            title = { Text("Delete Note") },
            text = { Text("Are you sure you want to delete this note?") },
            confirmButton = {
                Button(
                    onClick = {
                        onDelete()
                        showDeleteConfirmation = false
                    }
                ) { Text("Delete") }
            },
            dismissButton = {
                Button(onClick = { showDeleteConfirmation = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
