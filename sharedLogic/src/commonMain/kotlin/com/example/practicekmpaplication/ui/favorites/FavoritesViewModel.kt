package com.example.practicekmpaplication.ui.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practicekmpaplication.domain.model.AppResult
import com.example.practicekmpaplication.domain.model.Character
import com.example.practicekmpaplication.domain.usecase.favorites.GetFavoritesStreamUseCase
import com.example.practicekmpaplication.domain.usecase.favorites.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel de la pestaña Favoritos.
 *
 * Observa la base de datos: no hay que "recargar" nunca. Al quitar un favorito desde
 * aquí, desde la lista o desde el detalle, Room emite la lista nueva y la pantalla se
 * actualiza sola. Funciona sin conexión.
 */
class FavoritesViewModel(
    private val getFavoritesStream: GetFavoritesStreamUseCase,
    private val toggleFavorite: ToggleFavoriteUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(FavoritesUiState())
    val uiState: StateFlow<FavoritesUiState> = _uiState.asStateFlow()

    init {
        getFavoritesStream()
            .onEach { favorites ->
                _uiState.update { it.copy(isLoading = false, favorites = favorites) }
            }
            .launchIn(viewModelScope)
    }

    /** El usuario pulsó el corazón de un favorito: se quita de la lista. */
    fun onFavoriteClick(character: Character) {
        viewModelScope.launch {
            val result = toggleFavorite(character, isFavorite = true)
            if (result is AppResult.Error) {
                _uiState.update { it.copy(favoriteError = result.error) }
            }
        }
    }

    /** La pantalla ya mostró el error del favorito. */
    fun onFavoriteErrorShown() {
        _uiState.update { it.copy(favoriteError = null) }
    }
}
