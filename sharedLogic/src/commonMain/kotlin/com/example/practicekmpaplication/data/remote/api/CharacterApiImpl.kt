package com.example.practicekmpaplication.data.remote.api

import com.example.practicekmpaplication.data.remote.dto.CharacterDto
import com.example.practicekmpaplication.data.remote.dto.CharacterResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

/**
 * Implementación de [CharacterApi] con Ktor.
 *
 * Recibe el [HttpClient] ya configurado (URL base, JSON, timeouts) desde Koin;
 * aquí solo se indican las rutas. `body()` convierte el JSON en el DTO.
 */
class CharacterApiImpl(
    private val httpClient: HttpClient,
) : CharacterApi {

    override suspend fun getCharacters(): CharacterResponseDto =
        httpClient.get("character").body()

    override suspend fun getCharacter(id: Int): CharacterDto =
        httpClient.get("character/$id").body()
}
