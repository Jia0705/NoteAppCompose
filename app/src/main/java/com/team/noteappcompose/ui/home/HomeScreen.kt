package com.team.noteappcompose.ui.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.team.noteappcompose.data.model.Note
import com.team.noteappcompose.ui.navigation.Screen
import androidx.core.graphics.toColorInt

@Composable
fun HomeScreen(
    navController: NavController
) {
    val viewModel: HomeViewModel = hiltViewModel()
    val notes = viewModel.notes.collectAsState().value

    Home(
        notes = notes,
        navToAddScreen = { navController.navigate(Screen.Add) },
        navToDetailScreen = { navController.navigate(Screen.Detail(it)) },
        navToUpdateScreen = { navController.navigate(Screen.Update(it)) },
        onDeleteNote = { viewModel.deleteNote(it) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Home(
    notes: List<Note>,
    navToAddScreen: () -> Unit,
    navToDetailScreen: (String) -> Unit,
    navToUpdateScreen: (String) -> Unit,
    onDeleteNote: (String) -> Unit
) {
    var deleteConfirmation by remember { mutableStateOf<Note?>(null) }
    var selectedNote by remember { mutableStateOf<Note?>(null) }
    var showBottomSheet by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {

        if (notes.isEmpty()) {
            Text(
                text = "No notes yet",
                modifier = Modifier.align(Alignment.Center),
                style = MaterialTheme.typography.titleMedium
            )
        } else {

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(16.dp)
            ) {
                items(notes.size) { idx ->
                    val note = notes[idx]

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1f)
                            .pointerInput(Unit) {
                                detectTapGestures(
                                    onLongPress = {
                                        selectedNote = note
                                        showBottomSheet = true
                                    },
                                    onTap = {
                                        navToDetailScreen(note.id!!)
                                    }
                                )
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = Color(note.color.ifBlank { "#FFFFFF" }.toColorInt())
                        ),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp)
                        ) {
                            Text(
                                text = note.title,
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = note.desc,
                                style = MaterialTheme.typography.bodySmall,
                                maxLines = 5,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = navToAddScreen,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = "Add")
        }
    }

    // Bottom sheet
    if (showBottomSheet && selectedNote != null) {
        ModalBottomSheet(
            onDismissRequest = { showBottomSheet = false }
        ) {
            Column(Modifier.fillMaxWidth().padding(16.dp)) {

                Text(
                    "Edit",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                        .clickable {
                            showBottomSheet = false
                            navToUpdateScreen(selectedNote!!.id!!)
                        },
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    "Delete",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                        .clickable {
                            showBottomSheet = false
                            deleteConfirmation = selectedNote
                        },
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    "Cancel",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                        .clickable {
                            showBottomSheet = false
                        },
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }

    // Delete confirmation
    deleteConfirmation?.let { item ->
        AlertDialog(
            onDismissRequest = { deleteConfirmation = null },
            title = { Text("Delete Note") },
            text = { Text("Are you sure you want to delete this note?") },
            confirmButton = {
                Button(
                    onClick = {
                        item.id?.let { onDeleteNote(it) }
                        deleteConfirmation = null
                    }
                ) { Text("Delete") }
            },
            dismissButton = {
                Button(onClick = { deleteConfirmation = null }) {
                    Text("Cancel")
                }
            }
        )
    }
}
