package com.example.practicekmpaplication.ui.characterdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practicekmpaplication.domain.model.AppResult
import com.example.practicekmpaplication.domain.usecase.characterdetail.GetCharacterDetailUseCase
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
 * ViewModel del detalle de un personaje.
 *
 * [characterId] no lo resuelve Koin por sí solo: lo pasa la pantalla al pedir el
 * ViewModel (`koinViewModel { parametersOf(id) }`). Ver `di/UiModule.kt`.
 */
class CharacterDetailViewModel(
    private val characterId: Int,
    private val getCharacterDetail: GetCharacterDetailUseCase,
    private val getFavoriteIds: GetFavoriteIdsStreamUseCase,
    private val toggleFavorite: ToggleFavoriteUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(CharacterDetailUiState())
    val uiState: StateFlow<CharacterDetailUiState> = _uiState.asStateFlow()

    init {
        loadCharacter()
        observeFavorite()
    }

    /** Vuelve a pedir el personaje (botón "Reintentar"). */
    fun retry() = loadCharacter()

    /** El usuario pulsó el corazón. */
    fun onFavoriteClick() {
        val character = _uiState.value.character ?: return
        viewModelScope.launch {
            val result = toggleFavorite(character, _uiState.value.isFavorite)
            if (result is AppResult.Error) {
                _uiState.update { it.copy(favoriteError = result.error) }
            }
        }
    }

    /** La pantalla ya mostró el error del favorito. */
    fun onFavoriteErrorShown() {
        _uiState.update { it.copy(favoriteError = null) }
    }

    private fun loadCharacter() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            when (val result = getCharacterDetail(characterId)) {
                is AppResult.Success -> _uiState.update {
                    it.copy(isLoading = false, character = result.data)
                }
                is AppResult.Error -> _uiState.update {
                    it.copy(isLoading = false, error = result.error)
                }
            }
        }
    }

    private fun observeFavorite() {
        getFavoriteIds()
            .onEach { ids -> _uiState.update { it.copy(isFavorite = characterId in ids) } }
            .launchIn(viewModelScope)
    }
}
