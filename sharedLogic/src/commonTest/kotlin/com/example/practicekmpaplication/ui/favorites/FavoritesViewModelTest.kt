package com.example.practicekmpaplication.ui.favorites

import com.example.practicekmpaplication.domain.model.AppError
import com.example.practicekmpaplication.domain.usecase.favorites.GetFavoritesStreamUseCase
import com.example.practicekmpaplication.domain.usecase.favorites.ToggleFavoriteUseCase
import com.example.practicekmpaplication.fake.FakeFavoriteRepository
import com.example.practicekmpaplication.testutil.MainDispatcherTest
import com.example.practicekmpaplication.testutil.testCharacter
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

/**
 * Tests de [FavoritesViewModel]. Usa fakes (ver `fake/`) en lugar de dependencias reales.
 */
class FavoritesViewModelTest : MainDispatcherTest() {

    private val rick = testCharacter(id = 1)
    private val morty = testCharacter(id = 2, name = "Morty Smith")
    private val repository = FakeFavoriteRepository(listOf(rick, morty))

    private fun createViewModel() = FavoritesViewModel(
        getFavoritesStream = GetFavoritesStreamUseCase(repository),
        toggleFavorite = ToggleFavoriteUseCase(repository),
    )

    @Test
    fun muestra_los_favoritos_guardados() {
        val state = createViewModel().uiState.value

        assertFalse(state.isLoading)
        assertEquals(listOf(rick, morty), state.favorites)
    }

    @Test
    fun se_actualiza_solo_cuando_cambian_los_favoritos() {
        val viewModel = createViewModel()

        repository.favorites.value = listOf(morty)

        assertEquals(listOf(morty), viewModel.uiState.value.favorites)
    }

    @Test
    fun pulsar_el_corazon_quita_el_favorito() {
        val viewModel = createViewModel()

        viewModel.onFavoriteClick(rick)

        assertEquals(listOf(morty), viewModel.uiState.value.favorites)
    }

    @Test
    fun si_falla_al_quitarlo_muestra_el_error() {
        val viewModel = createViewModel()
        repository.error = AppError.Database

        viewModel.onFavoriteClick(rick)

        assertEquals(AppError.Database, viewModel.uiState.value.favoriteError)
    }
}
