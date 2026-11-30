package com.example.practicekmpaplication.data.mapper

import com.example.practicekmpaplication.data.local.entity.FavoriteCharacterEntity
import com.example.practicekmpaplication.data.remote.dto.CharacterDto
import com.example.practicekmpaplication.domain.model.Character
import com.example.practicekmpaplication.domain.model.CharacterStatus

/**
 * Conversiones entre los modelos de `data` y el modelo de dominio [Character].
 *
 * Son funciones de extensión: `dto.toDomain()`. Viven en `data` porque conocen los
 * DTOs y entidades; el dominio no sabe que existen.
 */
fun CharacterDto.toDomain(): Character = Character(
    id = id,
    name = name,
    status = status.toCharacterStatus(),
    species = species,
    gender = gender,
    origin = origin.name,
    location = location.name,
    imageUrl = imageUrl,
)

/** De la fila de Room al modelo de dominio. */
fun FavoriteCharacterEntity.toDomain(): Character = Character(
    id = id,
    name = name,
    status = CharacterStatus.entries.firstOrNull { it.name == status } ?: CharacterStatus.UNKNOWN,
    species = species,
    gender = gender,
    origin = origin,
    location = location,
    imageUrl = imageUrl,
)

/** Del modelo de dominio a la fila de Room, para guardarlo como favorito. */
fun Character.toEntity(): FavoriteCharacterEntity = FavoriteCharacterEntity(
    id = id,
    name = name,
    status = status.name,
    species = species,
    gender = gender,
    origin = origin,
    location = location,
    imageUrl = imageUrl,
)

/** La API envía "Alive", "Dead" o "unknown"; cualquier otro valor se trata como desconocido. */
private fun String.toCharacterStatus(): CharacterStatus = when (lowercase()) {
    "alive" -> CharacterStatus.ALIVE
    "dead" -> CharacterStatus.DEAD
    else -> CharacterStatus.UNKNOWN
}
