package com.example.practicekmpaplication.data.remote.dto

import kotlinx.serialization.Serializable

/**
 * Respuesta de la lista de personajes (`/api/character`).
 *
 * La API devuelve `{ "info": {…}, "results": [ … ] }`. `info` trae los datos de
 * paginación, que esta plantilla no usa (solo carga la primera página), así que
 * solo se declara `results`.
 */
@Serializable
data class CharacterResponseDto(
    val results: List<CharacterDto>,
)
