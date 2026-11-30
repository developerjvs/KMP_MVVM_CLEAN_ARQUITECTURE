package com.example.practicekmpaplication.fake

import com.example.practicekmpaplication.data.datasource.CharacterRemoteDataSource
import com.example.practicekmpaplication.data.remote.dto.CharacterDto

/**
 * Doble de test de [CharacterRemoteDataSource]. Como la fuente real, **lanza
 * excepciones** cuando falla: así se comprueba que el repositorio las captura.
 */
class FakeCharacterRemoteDataSource(
    var characters: List<CharacterDto> = emptyList(),
) : CharacterRemoteDataSource {

    /** Si no es `null`, todas las llamadas lanzan esta excepción. */
    var exception: Throwable? = null

    override suspend fun getCharacters(): List<CharacterDto> {
        exception?.let { throw it }
        return characters
    }

    override suspend fun getCharacter(id: Int): CharacterDto {
        exception?.let { throw it }
        return characters.first { it.id == id }
    }
}
