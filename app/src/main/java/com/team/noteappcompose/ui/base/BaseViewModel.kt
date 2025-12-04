package com.team.noteappcompose.ui.base

import androidx.lifecycle.ViewModel
import com.team.noteappcompose.ui.utils.LoadingManager
import com.team.noteappcompose.ui.utils.SnackbarController
import com.team.noteappcompose.ui.utils.SnackbarEvent
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

open class BaseViewModel : ViewModel() {
    suspend fun <T> safeApiCall(
        errorMsg: String = "Something went wrong",
        func: suspend () -> T?
    ): T? {

        LoadingManager.show()

        return try {
            val result = withContext(Dispatchers.IO) {
                func()
            }
            LoadingManager.hide()
            result
        } catch (e: Exception) {
            LoadingManager.hide()

            // Always send snackbar from Main thread
            withContext(Dispatchers.Main) {
                SnackbarController.sendEvent(SnackbarEvent(errorMsg))
            }
            null
        }
    }
}
