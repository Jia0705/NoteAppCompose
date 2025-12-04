package com.team.noteappcompose.ui.profile

import androidx.lifecycle.ViewModel
import com.team.noteappcompose.service.AuthService
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    val authService: AuthService
) : ViewModel()
