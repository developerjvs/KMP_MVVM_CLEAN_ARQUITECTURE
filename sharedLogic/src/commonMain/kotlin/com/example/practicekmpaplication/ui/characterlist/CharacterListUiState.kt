package com.example.practicekmpaplication.ui.characterlist

import com.example.practicekmpaplication.domain.model.AppError
import com.example.practicekmpaplication.domain.model.Character

/**
 * Todo lo que la pantalla de lista necesita para dibujarse, en un único objeto inmutable.
 *
 * La pantalla no decide nada: solo pinta este estado. Cuando algo cambia, el ViewModel
 * emite una copia nueva (`copy(...)`) y la interfaz se redibuja.
 *
 * @property isLoading se está cargando la lista.
 * @property characters personajes a mostrar.
 * @property favoriteIds ids de los favoritos, para pintar el corazón lleno.
 * @property error error al cargar la lista; la pantalla muestra un mensaje y "Reintentar".
 * @property favoriteError evento de una sola vez: falló al guardar o quitar un favorito.
 *   La pantalla lo muestra (por ejemplo en un Snackbar) y avisa con `onFavoriteErrorShown()`.
 */
data class CharacterListUiState(
    val isLoading: Boolean = true,
    val characters: List<Character> = emptyList(),
    val favoriteIds: Set<Int> = emptySet(),
    val error: AppError? = null,
    val favoriteError: AppError? = null,
)
