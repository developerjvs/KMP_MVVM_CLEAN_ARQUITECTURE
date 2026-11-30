package com.example.practicekmpaplication.fake

import com.example.practicekmpaplication.domain.model.AppError
import com.example.practicekmpaplication.domain.model.AppResult
import com.example.practicekmpaplication.domain.model.Character
import com.example.practicekmpaplication.domain.repository.CharacterRepository

/**
 * Doble de test de [CharacterRepository]: una implementación real y sencilla que
 * guarda los personajes en memoria.
 *
 * Se prefiere un fake escrito a mano a una librería de mocks: se lee como código
 * normal y se reutiliza en todos los tests.
 */
class FakeCharacterRepository(
    var characters: List<Character> = emptyList(),
) : CharacterRepository {

    /** Si no es `null`, todas las llamadas devuelven este error. */
    var error: AppError? = null

    override suspend fun getCharacters(): AppResult<List<Character>> =
        error?.let { AppResult.Error(it) } ?: AppResult.Success(characters)

    override suspend fun getCharacter(id: Int): AppResult<Character> {
        error?.let { return AppResult.Error(it) }
        val character = characters.firstOrNull { it.id == id }
            ?: return AppResult.Error(AppError.NotFound)
        return AppResult.Success(character)
    }
}
