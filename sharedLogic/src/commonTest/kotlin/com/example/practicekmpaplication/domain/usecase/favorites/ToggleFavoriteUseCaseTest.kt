package com.example.practicekmpaplication.domain.usecase.favorites

import com.example.practicekmpaplication.domain.model.AppResult
import com.example.practicekmpaplication.fake.FakeFavoriteRepository
import com.example.practicekmpaplication.testutil.testCharacter
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Tests de [ToggleFavoriteUseCase]. Usa fakes (ver `fake/`) en lugar de dependencias reales.
 */
class ToggleFavoriteUseCaseTest {

    private val repository = FakeFavoriteRepository()
    private val toggleFavorite = ToggleFavoriteUseCase(repository)

    @Test
    fun si_no_era_favorito_lo_guarda() = runTest {
        val rick = testCharacter(id = 1)

        val result = toggleFavorite(rick, isFavorite = false)

        assertEquals(AppResult.Success(Unit), result)
        assertEquals(listOf(rick), repository.favorites.value)
    }

    @Test
    fun si_era_favorito_lo_quita() = runTest {
        val rick = testCharacter(id = 1)
        repository.favorites.value = listOf(rick)

        toggleFavorite(rick, isFavorite = true)

        assertEquals(emptyList(), repository.favorites.value)
    }
}
