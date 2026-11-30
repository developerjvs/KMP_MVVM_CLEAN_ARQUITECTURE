package com.example.practicekmpaplication.testutil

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
