package com.example.practicekmpaplication.domain.repository

import com.example.practicekmpaplication.domain.model.AppResult
import com.example.practicekmpaplication.domain.model.Character

/**
 * Contrato para obtener personajes de la API.
 *
 * El dominio declara **qué** necesita; la capa `data` decide **cómo** obtenerlo
 * (`CharacterRepositoryImpl`, con Ktor). Así el dominio no depende de ninguna librería.
 */
interface CharacterRepository {

    /** Devuelve la primera página de personajes (20). */
    suspend fun getCharacters(): AppResult<List<Character>>

    /** Devuelve un personaje por su [id]. */
    suspend fun getCharacter(id: Int): AppResult<Character>
}
