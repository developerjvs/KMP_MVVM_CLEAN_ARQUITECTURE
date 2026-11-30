package com.example.practicekmpaplication.data.repository

import com.example.practicekmpaplication.domain.model.AppError
import com.example.practicekmpaplication.domain.model.AppResult
import com.example.practicekmpaplication.fake.FakeCharacterRemoteDataSource
import com.example.practicekmpaplication.testutil.testCharacter
import com.example.practicekmpaplication.testutil.testCharacterDto
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlinx.io.IOException
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Tests de [CharacterRepositoryImpl]. Usa fakes (ver `fake/`) en lugar de dependencias reales.
 */
class CharacterRepositoryImplTest {

    private val dataSource = FakeCharacterRemoteDataSource()

    @Test
    fun convierte_los_DTOs_en_modelos_de_dominio() = runTest {
        val repository = CharacterRepositoryImpl(dataSource, StandardTestDispatcher(testScheduler))
        dataSource.characters = listOf(testCharacterDto(id = 1), testCharacterDto(id = 2))

        val result = repository.getCharacters()

        assertEquals(AppResult.Success(listOf(testCharacter(id = 1), testCharacter(id = 2))), result)
    }

    @Test
    fun devuelve_un_personaje_por_id() = runTest {
        val repository = CharacterRepositoryImpl(dataSource, StandardTestDispatcher(testScheduler))
        dataSource.characters = listOf(testCharacterDto(id = 1), testCharacterDto(id = 2))

        assertEquals(AppResult.Success(testCharacter(id = 2)), repository.getCharacter(2))
    }

    @Test
    fun un_error_de_conexion_se_convierte_en_AppError_Network() = runTest {
        val repository = CharacterRepositoryImpl(dataSource, StandardTestDispatcher(testScheduler))
        dataSource.exception = IOException("sin conexión")

        assertEquals(AppResult.Error(AppError.Network), repository.getCharacters())
    }
}
