package com.team.noteappcompose.ui.splash

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.team.noteappcompose.service.AuthService
import com.team.noteappcompose.ui.navigation.Screen
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    navController: NavController,
    authService: AuthService = hiltViewModel<SplashViewModel>().authService
) {
    LaunchedEffect(Unit) {
        delay(1200)

        val next = if (authService.getCurrentUser() != null) {
            Screen.Home
        } else {
            Screen.Login
        }

        navController.navigate(next) {
            popUpTo(Screen.Splash) { inclusive = true }
            launchSingleTop = true
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "NoteApp",
            style = MaterialTheme.typography.displayMedium
        )
    }
}
