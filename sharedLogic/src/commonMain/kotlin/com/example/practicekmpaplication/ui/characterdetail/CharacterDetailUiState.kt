package com.example.practicekmpaplication.ui.characterdetail

import com.example.practicekmpaplication.domain.model.AppError
import com.example.practicekmpaplication.domain.model.Character

/**
 * Estado de la pantalla de detalle.
 *
 * @property isLoading se está cargando el personaje.
 * @property character el personaje, cuando ya ha cargado.
 * @property isFavorite si es favorito (corazón lleno).
 * @property error error al cargar; la pantalla muestra un mensaje y "Reintentar".
 * @property favoriteError evento de una sola vez: falló al guardar o quitar el favorito.
 */
data class CharacterDetailUiState(
    val isLoading: Boolean = true,
    val character: Character? = null,
    val isFavorite: Boolean = false,
    val error: AppError? = null,
    val favoriteError: AppError? = null,
)
