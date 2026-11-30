package com.example.practicekmpaplication.data.repository

import com.example.practicekmpaplication.data.datasource.CharacterRemoteDataSource
import com.example.practicekmpaplication.data.mapper.safeCall
import com.example.practicekmpaplication.data.mapper.toDomain
import com.example.practicekmpaplication.domain.model.AppResult
import com.example.practicekmpaplication.domain.model.Character
import com.example.practicekmpaplication.domain.repository.CharacterRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext

/**
 * Implementación de [CharacterRepository] (declarado en `domain`).
 *
 * Su trabajo:
 * 1. Pedir los datos a la fuente remota.
 * 2. Convertir los DTOs a modelos de dominio (`toDomain()`).
 * 3. Capturar cualquier excepción con `safeCall` y devolver un [AppResult].
 *
 * El dispatcher llega inyectado (no se escribe `Dispatchers.IO` aquí) para que los
 * tests puedan usar uno de prueba.
 */
class CharacterRepositoryImpl(
    private val remoteDataSource: CharacterRemoteDataSource,
    private val ioDispatcher: CoroutineDispatcher,
) : CharacterRepository {

    override suspend fun getCharacters(): AppResult<List<Character>> =
        withContext(ioDispatcher) {
            safeCall { remoteDataSource.getCharacters().map { it.toDomain() } }
        }

    override suspend fun getCharacter(id: Int): AppResult<Character> =
        withContext(ioDispatcher) {
            safeCall { remoteDataSource.getCharacter(id).toDomain() }
        }
}
