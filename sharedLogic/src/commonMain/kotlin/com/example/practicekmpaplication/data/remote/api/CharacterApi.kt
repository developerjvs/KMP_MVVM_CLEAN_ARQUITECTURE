package com.example.practicekmpaplication.data.remote.api

import com.example.practicekmpaplication.data.remote.dto.CharacterDto
import com.example.practicekmpaplication.data.remote.dto.CharacterResponseDto

/**
 * Endpoints de personajes de la API de Rick and Morty.
 *
 * Es la capa más cercana a HTTP: devuelve DTOs y **lanza excepciones** si algo falla.
 * Capturarlas y convertirlas en `AppResult` es trabajo del repositorio.
 */
interface CharacterApi {

    /** `GET /character`: primera página de personajes. */
    suspend fun getCharacters(): CharacterResponseDto

    /** `GET /character/{id}`: un personaje. */
    suspend fun getCharacter(id: Int): CharacterDto
}
