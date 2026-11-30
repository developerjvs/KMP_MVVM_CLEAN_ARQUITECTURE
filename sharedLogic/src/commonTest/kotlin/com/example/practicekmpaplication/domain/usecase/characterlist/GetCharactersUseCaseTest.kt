package com.example.practicekmpaplication.domain.usecase.characterlist

import com.example.practicekmpaplication.domain.model.AppError
import com.example.practicekmpaplication.domain.model.AppResult
import com.example.practicekmpaplication.fake.FakeCharacterRepository
import com.example.practicekmpaplication.testutil.testCharacter
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Tests de [GetCharactersUseCase]. Usa fakes (ver `fake/`) en lugar de dependencias reales.
 */
class GetCharactersUseCaseTest {

    private val repository = FakeCharacterRepository()
    private val getCharacters = GetCharactersUseCase(repository)

    @Test
    fun devuelve_los_personajes_del_repositorio() = runTest {
        val characters = listOf(testCharacter(id = 1), testCharacter(id = 2))
        repository.characters = characters

        assertEquals(AppResult.Success(characters), getCharacters())
    }

    @Test
    fun propaga_el_error_del_repositorio() = runTest {
        repository.error = AppError.Network

        assertEquals(AppResult.Error(AppError.Network), getCharacters())
    }
}
