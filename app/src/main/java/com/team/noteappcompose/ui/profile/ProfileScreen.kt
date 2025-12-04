package com.team.noteappcompose.ui.profile

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.team.noteappcompose.service.AuthService
import com.team.noteappcompose.ui.navigation.Screen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun Profile(
    navController: NavController,
    authService: AuthService = hiltViewModel<ProfileViewModel>().authService
) {
    val context = LocalContext.current
    val user = authService.user.collectAsStateWithLifecycle().value
    val scope = rememberCoroutineScope()

    fun signIn() {
        scope.launch(Dispatchers.IO) {
            authService.signIn(context)
        }
    }

    fun signOut() {
        scope.launch {
            authService.signOut()
            navController.navigate(Screen.Login) {
                popUpTo(0) { inclusive = true } // clear all backstack
            }
        }
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        if (user == null) {
            Button(onClick = { signIn() }) {
                Text("Sign in with Google")
            }

        } else {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(context)
                        .data(user.photoURL)
                        .build(),
                    contentDescription = null,
                    modifier = Modifier
                        .size(150.dp)
                        .clip(CircleShape)
                )

                Spacer(Modifier.height(16.dp))
                Text(user.name)

                Spacer(Modifier.height(12.dp))
                Text(user.email)

                Spacer(Modifier.height(20.dp))
                Button(onClick = { signOut() }) {
                    Text("Sign out")
                }
            }
        }
    }
}
