package com.example.practicekmpaplication.ui.favorites

import com.example.practicekmpaplication.domain.model.AppError
import com.example.practicekmpaplication.domain.model.Character

/**
 * Estado de la pestaña Favoritos.
 *
 * @property isLoading todavía no ha llegado la primera lista de la base de datos.
 * @property favorites personajes guardados (si está vacía, la pantalla lo indica).
 * @property favoriteError evento de una sola vez: falló al quitar un favorito.
 */
data class FavoritesUiState(
    val isLoading: Boolean = true,
    val favorites: List<Character> = emptyList(),
    val favoriteError: AppError? = null,
)
