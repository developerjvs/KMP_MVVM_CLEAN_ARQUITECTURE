package com.example.practicekmpaplication.ui.characterlist

import com.example.practicekmpaplication.domain.model.AppError
import com.example.practicekmpaplication.domain.usecase.characterlist.GetCharactersUseCase
import com.example.practicekmpaplication.domain.usecase.favorites.GetFavoriteIdsStreamUseCase
import com.example.practicekmpaplication.domain.usecase.favorites.ToggleFavoriteUseCase
import com.example.practicekmpaplication.fake.FakeCharacterRepository
import com.example.practicekmpaplication.fake.FakeFavoriteRepository
import com.example.practicekmpaplication.testutil.MainDispatcherTest
import com.example.practicekmpaplication.testutil.testCharacter
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull

/**
 * Tests de [CharacterListViewModel]. Usa fakes (ver `fake/`) en lugar de dependencias reales.
 */
class CharacterListViewModelTest : MainDispatcherTest() {

    private val characterRepository = FakeCharacterRepository()
    private val favoriteRepository = FakeFavoriteRepository()

    private fun createViewModel() = CharacterListViewModel(
        getCharacters = GetCharactersUseCase(characterRepository),
        getFavoriteIds = GetFavoriteIdsStreamUseCase(favoriteRepository),
        toggleFavorite = ToggleFavoriteUseCase(favoriteRepository),
    )

    @Test
    fun al_crearse_carga_los_personajes() {
        val characters = listOf(testCharacter(id = 1), testCharacter(id = 2))
        characterRepository.characters = characters

        val state = createViewModel().uiState.value

        assertFalse(state.isLoading)
        assertEquals(characters, state.characters)
        assertNull(state.error)
    }

    @Test
    fun si_falla_la_carga_muestra_el_error() {
        characterRepository.error = AppError.Network

        val state = createViewModel().uiState.value

        assertFalse(state.isLoading)
        assertEquals(AppError.Network, state.error)
    }

    @Test
    fun retry_vuelve_a_cargar_y_limpia_el_error() {
        characterRepository.error = AppError.Network
        val viewModel = createViewModel()

        characterRepository.error = null
        characterRepository.characters = listOf(testCharacter())
        viewModel.retry()

        assertNull(viewModel.uiState.value.error)
        assertEquals(listOf(testCharacter()), viewModel.uiState.value.characters)
    }

    @Test
    fun pulsar_el_corazon_marca_y_desmarca_el_favorito() {
        val rick = testCharacter(id = 1)
        characterRepository.characters = listOf(rick)
        val viewModel = createViewModel()

        viewModel.onFavoriteClick(rick)
        assertEquals(setOf(1), viewModel.uiState.value.favoriteIds)

        viewModel.onFavoriteClick(rick)
        assertEquals(emptySet(), viewModel.uiState.value.favoriteIds)
    }

    @Test
    fun si_falla_el_favorito_se_muestra_una_vez() {
        val viewModel = createViewModel()
        favoriteRepository.error = AppError.Database

        viewModel.onFavoriteClick(testCharacter())
        assertEquals(AppError.Database, viewModel.uiState.value.favoriteError)

        viewModel.onFavoriteErrorShown()
        assertNull(viewModel.uiState.value.favoriteError)
    }
}
