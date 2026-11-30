package com.example.practicekmpaplication.data.datasource

import com.example.practicekmpaplication.data.remote.api.CharacterApi
import com.example.practicekmpaplication.data.remote.dto.CharacterDto

/**
 * Implementación de [CharacterRemoteDataSource] que usa [CharacterApi].
 *
 * Extrae la lista de `results` de la respuesta paginada: al repositorio solo le
 * interesan los personajes.
 */
class CharacterRemoteDataSourceImpl(
    private val characterApi: CharacterApi,
) : CharacterRemoteDataSource {

    override suspend fun getCharacters(): List<CharacterDto> =
        characterApi.getCharacters().results

    override suspend fun getCharacter(id: Int): CharacterDto =
        characterApi.getCharacter(id)
}
