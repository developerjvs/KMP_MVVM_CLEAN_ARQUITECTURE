package com.example.practicekmpaplication.data.datasource

import com.example.practicekmpaplication.data.remote.dto.CharacterDto

/**
 * Fuente de datos remota de personajes.
 *
 * El repositorio depende de esta interfaz y no de la API ni de Ktor. Así:
 * - en los tests se sustituye por `FakeCharacterRemoteDataSource`;
 * - si un día los personajes vienen de otra API (o de varias), solo cambia la
 *   implementación.
 */
interface CharacterRemoteDataSource {

    suspend fun getCharacters(): List<CharacterDto>

    suspend fun getCharacter(id: Int): CharacterDto
}
