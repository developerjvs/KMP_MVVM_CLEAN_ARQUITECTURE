package com.example.practicekmpaplication.data.remote.dto

import kotlinx.serialization.Serializable

/**
 * Lugar (origen o ubicación actual) dentro del JSON de un personaje:
 * `"origin": { "name": "Earth (C-137)", "url": "…" }`.
 *
 * La app solo usa el nombre.
 */
@Serializable
data class LocationDto(
    val name: String,
)
