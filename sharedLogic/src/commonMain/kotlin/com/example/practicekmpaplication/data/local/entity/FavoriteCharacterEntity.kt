package com.example.practicekmpaplication.data.local.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey

/**
 * Fila de la tabla `favorite_characters` en Room.
 *
 * Guarda **todos los campos que muestra el detalle**: así un favorito se puede ver
 * aunque no haya conexión (ver `GetCharacterDetailUseCase`).
 *
 * Es un modelo de la capa `data`. Se convierte a `Character` con `toDomain()`
 * (ver `data/mapper/CharacterMapper.kt`).
 */
@Entity(tableName = "favorite_characters")
data class FavoriteCharacterEntity(
    // El id viene de la API, por eso no es autogenerado.
    @PrimaryKey val id: Int,
    val name: String,
    // Se guarda el nombre del enum CharacterStatus ("ALIVE", "DEAD", "UNKNOWN").
    val status: String,
    val species: String,
    val gender: String,
    val origin: String,
    val location: String,
    val imageUrl: String,
)
