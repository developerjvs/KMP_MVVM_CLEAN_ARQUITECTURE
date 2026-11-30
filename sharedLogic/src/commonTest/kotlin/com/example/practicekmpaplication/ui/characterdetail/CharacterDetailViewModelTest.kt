package com.example.practicekmpaplication.ui.characterdetail

import com.example.practicekmpaplication.domain.model.AppError
import com.example.practicekmpaplication.domain.usecase.characterdetail.GetCharacterDetailUseCase
import com.example.practicekmpaplication.domain.usecase.favorites.GetFavoriteIdsStreamUseCase
import com.example.practicekmpaplication.domain.usecase.favorites.ToggleFavoriteUseCase
import com.example.practicekmpaplication.fake.FakeCharacterRepository
import com.example.practicekmpaplication.fake.FakeFavoriteRepository
import com.example.practicekmpaplication.testutil.MainDispatcherTest
import com.example.practicekmpaplication.testutil.testCharacter
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/**
 * Tests de [CharacterDetailViewModel]. Usa fakes (ver `fake/`) en lugar de dependencias reales.
 */
class CharacterDetailViewModelTest : MainDispatcherTest() {

    private val rick = testCharacter(id = 1)
    private val characterRepository = FakeCharacterRepository(listOf(rick))
    private val favoriteRepository = FakeFavoriteRepository()

    private fun createViewModel(id: Int = 1) = CharacterDetailViewModel(
        characterId = id,
        getCharacterDetail = GetCharacterDetailUseCase(characterRepository, favoriteRepository),
        getFavoriteIds = GetFavoriteIdsStreamUseCase(favoriteRepository),
        toggleFavorite = ToggleFavoriteUseCase(favoriteRepository),
    )

    @Test
    fun carga_el_personaje_pedido() {
        val state = createViewModel().uiState.value

        assertFalse(state.isLoading)
        assertEquals(rick, state.character)
        assertFalse(state.isFavorite)
    }

    @Test
    fun si_no_existe_muestra_NotFound() {
        val state = createViewModel(id = 99).uiState.value

        assertEquals(AppError.NotFound, state.error)
    }

    @Test
    fun pulsar_el_corazon_lo_guarda_como_favorito() {
        val viewModel = createViewModel()

        viewModel.onFavoriteClick()

        assertTrue(viewModel.uiState.value.isFavorite)
        assertEquals(listOf(rick), favoriteRepository.favorites.value)
    }

    @Test
    fun sin_conexion_muestra_el_favorito_guardado() {
        favoriteRepository.favorites.value = listOf(rick)
        characterRepository.error = AppError.Network

        val state = createViewModel().uiState.value

        assertEquals(rick, state.character)
        assertTrue(state.isFavorite)
    }
}
