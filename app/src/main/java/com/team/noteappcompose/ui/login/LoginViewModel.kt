package com.team.noteappcompose.ui.login

import androidx.lifecycle.ViewModel
import com.team.noteappcompose.service.AuthService
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    val authService: AuthService
) : ViewModel()
