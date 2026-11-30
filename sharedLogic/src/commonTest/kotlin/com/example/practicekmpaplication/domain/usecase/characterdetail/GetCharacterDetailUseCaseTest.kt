package com.example.practicekmpaplication.domain.usecase.characterdetail

import com.example.practicekmpaplication.domain.model.AppError
import com.example.practicekmpaplication.domain.model.AppResult
import com.example.practicekmpaplication.fake.FakeCharacterRepository
import com.example.practicekmpaplication.fake.FakeFavoriteRepository
import com.example.practicekmpaplication.testutil.testCharacter
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Tests de [GetCharacterDetailUseCase]. Usa fakes (ver `fake/`) en lugar de dependencias reales.
 */
class GetCharacterDetailUseCaseTest {

    private val characterRepository = FakeCharacterRepository()
    private val favoriteRepository = FakeFavoriteRepository()
    private val getCharacterDetail = GetCharacterDetailUseCase(characterRepository, favoriteRepository)

    @Test
    fun devuelve_el_personaje_de_la_API() = runTest {
        val rick = testCharacter(id = 1)
        characterRepository.characters = listOf(rick)

        assertEquals(AppResult.Success(rick), getCharacterDetail(1))
    }

    @Test
    fun si_la_API_falla_y_es_favorito_devuelve_la_copia_guardada() = runTest {
        val rick = testCharacter(id = 1)
        characterRepository.error = AppError.Network
        favoriteRepository.favorites.value = listOf(rick)

        assertEquals(AppResult.Success(rick), getCharacterDetail(1))
    }

    @Test
    fun si_la_API_falla_y_no_es_favorito_devuelve_el_error_de_la_API() = runTest {
        characterRepository.error = AppError.Network

        assertEquals(AppResult.Error(AppError.Network), getCharacterDetail(1))
    }
}
