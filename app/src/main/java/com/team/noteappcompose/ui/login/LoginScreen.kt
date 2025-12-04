package com.team.noteappcompose.ui.login

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.team.noteappcompose.service.AuthService
import com.team.noteappcompose.ui.navigation.Screen
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    navController: NavController,
    authService: AuthService = hiltViewModel<LoginViewModel>().authService
) {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    fun signIn() {
        scope.launch {
            authService.signIn(context)
        }
    }

    // Navigate to home when user logs in
    LaunchedEffect(Unit) {
        authService.user.collect { user ->
            if (user != null) {
                navController.navigate(Screen.Home) {
                    popUpTo(Screen.Login) { inclusive = true }
                }
            }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(onClick = { signIn() }) {
            Text("Sign in with Google")
        }
    }
}
