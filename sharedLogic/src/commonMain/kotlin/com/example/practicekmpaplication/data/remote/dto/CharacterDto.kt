package com.example.practicekmpaplication.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Personaje tal y como lo devuelve la API (`/api/character/{id}`).
 *
 * Es un **DTO** (Data Transfer Object): copia la forma del JSON y solo vive en la capa
 * `data`. Nunca llega al dominio ni a la interfaz; se convierte a `Character` con
 * `toDomain()` (ver `data/mapper/CharacterMapper.kt`).
 *
 * Solo declara los campos que usa la app; el resto del JSON se ignora
 * (`ignoreUnknownKeys = true` en `HttpClientFactory`).
 */
@Serializable
data class CharacterDto(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val gender: String,
    val origin: LocationDto,
    val location: LocationDto,
    @SerialName("image") val imageUrl: String,
)
