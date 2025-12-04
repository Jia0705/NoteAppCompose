package com.team.noteappcompose.ui.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.team.noteappcompose.ui.navigation.Screen
import com.team.noteappcompose.ui.utils.LoadingManager
import com.team.noteappcompose.ui.utils.refreshlistener

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    navController: NavController
) {
    val viewModel: DetailViewModel = hiltViewModel()
    val note = viewModel.note.collectAsStateWithLifecycle().value

    LaunchedEffect(note) {
        LoadingManager.hide()
        
        // If note becomes null after a refresh (deleted), go back to home
        if (note == null && viewModel.note.value == null) {
            navController.popBackStack()
        }
    }
    
    LaunchedEffect(Unit) {
        // Listen for refresh signal from update screen
        refreshlistener(navController) {
            viewModel.refreshNote()
        }
    }

    if (note != null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(note.color.ifBlank { "#FFFFFF" }.toColorInt()))
        ) {
            // Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 64.dp, start = 24.dp, end = 24.dp, bottom = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    Text(
                        text = "Title",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black.copy(alpha = 0.6f)
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = note.title,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Spacer(Modifier.height(24.dp))

                    Text(
                        text = "Description",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black.copy(alpha = 0.6f)
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = note.desc,
                        fontSize = 16.sp,
                        color = Color.Black.copy(alpha = 0.8f),
                        lineHeight = 24.sp
                    )
                }

                // Edit
                Button(
                    onClick = { navController.navigate(Screen.Update(note.id!!)) },
                    modifier = Modifier
                        .fillMaxWidth(0.6f)
                        .padding(bottom = 16.dp),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Icon(
                        Icons.Filled.Edit,
                        contentDescription = "Edit",
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Edit", fontSize = 16.sp)
                }
            }
        }
    } else {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    }
}
