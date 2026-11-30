package com.example.practicekmpaplication.testutil

import com.example.practicekmpaplication.data.remote.dto.CharacterDto
import com.example.practicekmpaplication.data.remote.dto.LocationDto
import com.example.practicekmpaplication.domain.model.Character
import com.example.practicekmpaplication.domain.model.CharacterStatus

/**
 * Crea un [Character] de prueba. Los parámetros tienen valores por defecto para que
 * cada test solo indique lo que le importa: `testCharacter(id = 2)`.
 */
fun testCharacter(
    id: Int = 1,
    name: String = "Rick Sanchez",
    status: CharacterStatus = CharacterStatus.ALIVE,
): Character = Character(
    id = id,
    name = name,
    status = status,
    species = "Human",
    gender = "Male",
    origin = "Earth (C-137)",
    location = "Citadel of Ricks",
    imageUrl = "https://rickandmortyapi.com/api/character/avatar/$id.jpeg",
)

/** DTO de prueba equivalente a [testCharacter]: lo que devolvería la API. */
fun testCharacterDto(
    id: Int = 1,
    name: String = "Rick Sanchez",
    status: String = "Alive",
): CharacterDto = CharacterDto(
    id = id,
    name = name,
    status = status,
    species = "Human",
    gender = "Male",
    origin = LocationDto("Earth (C-137)"),
    location = LocationDto("Citadel of Ricks"),
    imageUrl = "https://rickandmortyapi.com/api/character/avatar/$id.jpeg",
)

/** JSON de un personaje tal y como lo envía la API (con campos que la app ignora). */
fun characterJson(id: Int = 1): String = """
    {
      "id": $id,
      "name": "Rick Sanchez",
      "status": "Alive",
      "species": "Human",
      "type": "",
      "gender": "Male",
      "origin": { "name": "Earth (C-137)", "url": "https://rickandmortyapi.com/api/location/1" },
      "location": { "name": "Citadel of Ricks", "url": "https://rickandmortyapi.com/api/location/3" },
      "image": "https://rickandmortyapi.com/api/character/avatar/$id.jpeg",
      "episode": ["https://rickandmortyapi.com/api/episode/1"],
      "url": "https://rickandmortyapi.com/api/character/$id",
      "created": "2017-11-04T18:48:46.250Z"
    }
""".trimIndent()
