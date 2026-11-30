package com.example.practicekmpaplication.domain.usecase.characterdetail

import com.example.practicekmpaplication.domain.model.AppResult
import com.example.practicekmpaplication.domain.model.Character
import com.example.practicekmpaplication.domain.repository.CharacterRepository
import com.example.practicekmpaplication.domain.repository.FavoriteRepository

/**
 * Caso de uso: obtener el detalle de un personaje.
 *
 * Ejemplo de lógica de negocio que combina dos repositorios:
 * 1. Pide el personaje a la API.
 * 2. Si falla (por ejemplo, sin conexión) y el personaje es favorito, devuelve la
 *    copia guardada en la base de datos.
 * 3. Si no es favorito, devuelve el error original de la API.
 */
class GetCharacterDetailUseCase(
    private val characterRepository: CharacterRepository,
    private val favoriteRepository: FavoriteRepository,
) {
    suspend operator fun invoke(id: Int): AppResult<Character> {
        val remote = characterRepository.getCharacter(id)
        if (remote is AppResult.Success) return remote

        val saved = favoriteRepository.getFavorite(id)
        return if (saved is AppResult.Success && saved.data != null) {
            AppResult.Success(saved.data)
        } else {
            remote
        }
    }
}
