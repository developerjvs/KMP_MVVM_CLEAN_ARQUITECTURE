package com.example.practicekmpaplication.ui.components

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.example.practicekmpaplication.domain.model.AppError
import com.example.practicekmpaplication.ui.common.toMessage

/**
 * Muestra un evento de una sola vez (un error al guardar o quitar un favorito) en un
 * Snackbar y avisa al ViewModel con [onShown] para que lo marque como consumido.
 *
 * Así el evento vive en el `UiState` y no se pierde ni se repite al girar la pantalla.
 */
@Composable
fun FavoriteErrorSnackbarEffect(
    error: AppError?,
    snackbarHostState: SnackbarHostState,
    onShown: () -> Unit,
) {
    val message = error?.toMessage() ?: return
    LaunchedEffect(error) {
        snackbarHostState.showSnackbar(message)
        onShown()
    }
}
