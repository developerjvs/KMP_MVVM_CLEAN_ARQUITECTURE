package com.example.practicekmpaplication.domain.usecase.favorites

import com.example.practicekmpaplication.domain.model.AppResult
import com.example.practicekmpaplication.domain.model.Character
import com.example.practicekmpaplication.domain.repository.FavoriteRepository

/**
 * Caso de uso: pulsar el corazón.
 *
 * Si el personaje ya era favorito, lo quita; si no, lo guarda. Quien lo llama indica
 * el estado actual ([isFavorite]), que ya conoce porque observa los favoritos.
 */
class ToggleFavoriteUseCase(
    private val favoriteRepository: FavoriteRepository,
) {
    suspend operator fun invoke(character: Character, isFavorite: Boolean): AppResult<Unit> =
        if (isFavorite) {
            favoriteRepository.removeFavorite(character.id)
        } else {
            favoriteRepository.addFavorite(character)
        }
}
