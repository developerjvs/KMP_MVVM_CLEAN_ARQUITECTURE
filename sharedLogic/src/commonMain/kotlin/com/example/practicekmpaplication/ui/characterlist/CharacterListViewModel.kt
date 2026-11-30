package com.example.practicekmpaplication.ui.characterlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practicekmpaplication.domain.model.AppResult
import com.example.practicekmpaplication.domain.model.Character
import com.example.practicekmpaplication.domain.usecase.characterlist.GetCharactersUseCase
import com.example.practicekmpaplication.domain.usecase.favorites.GetFavoriteIdsStreamUseCase
import com.example.practicekmpaplication.domain.usecase.favorites.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel de la lista de personajes (patrón MVVM).
 *
 * - Recibe **casos de uso**, nunca repositorios.
 * - Expone un único [uiState]; la pantalla lo observa y se redibuja.
 * - Las acciones del usuario llegan como funciones (`retry()`, `onFavoriteClick()`).
 *
 * Está en `sharedLogic` (no en `androidApp`) para que la interfaz SwiftUI de iOS pueda
 * reutilizarlo en el futuro. Por eso no usa nada de Android ni de Compose.
 */
class CharacterListViewModel(
    private val getCharacters: GetCharactersUseCase,
    private val getFavoriteIds: GetFavoriteIdsStreamUseCase,
    private val toggleFavorite: ToggleFavoriteUseCase,
) : ViewModel() {

    // Privado y mutable dentro; público y de solo lectura fuera.
    private val _uiState = MutableStateFlow(CharacterListUiState())
    val uiState: StateFlow<CharacterListUiState> = _uiState.asStateFlow()

    init {
        loadCharacters()
        observeFavorites()
    }

    /** Vuelve a pedir la lista (botón "Reintentar"). */
    fun retry() = loadCharacters()

    /** El usuario pulsó el corazón de [character]. */
    fun onFavoriteClick(character: Character) {
        viewModelScope.launch {
            val isFavorite = character.id in _uiState.value.favoriteIds
            val result = toggleFavorite(character, isFavorite)
            if (result is AppResult.Error) {
                _uiState.update { it.copy(favoriteError = result.error) }
            }
            // Si va bien no hay que hacer nada: observeFavorites() recibe el cambio.
        }
    }

    /** La pantalla ya mostró el error del favorito: se marca como consumido. */
    fun onFavoriteErrorShown() {
        _uiState.update { it.copy(favoriteError = null) }
    }

    private fun loadCharacters() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            when (val result = getCharacters()) {
                is AppResult.Success -> _uiState.update {
                    it.copy(isLoading = false, characters = result.data)
                }
                is AppResult.Error -> _uiState.update {
                    it.copy(isLoading = false, error = result.error)
                }
            }
        }
    }

    private fun observeFavorites() {
        getFavoriteIds()
            .onEach { ids -> _uiState.update { it.copy(favoriteIds = ids) } }
            .launchIn(viewModelScope)
    }
}
