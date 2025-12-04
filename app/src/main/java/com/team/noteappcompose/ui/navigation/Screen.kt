package com.team.noteappcompose.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {
    @Serializable object Home: Screen()
    @Serializable object Add: Screen()
    @Serializable data class Update(val noteId: String): Screen()
    @Serializable data class Detail(val noteId: String): Screen()
    @Serializable object Profile: Screen()
    @Serializable object Login: Screen()
    @Serializable object Splash: Screen()
}