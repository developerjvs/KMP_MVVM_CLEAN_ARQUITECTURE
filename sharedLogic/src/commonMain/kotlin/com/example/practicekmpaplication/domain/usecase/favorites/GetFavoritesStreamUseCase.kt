package com.example.practicekmpaplication.domain.usecase.favorites

import com.example.practicekmpaplication.domain.model.Character
import com.example.practicekmpaplication.domain.repository.FavoriteRepository
import kotlinx.coroutines.flow.Flow

/**
 * Caso de uso: observar la lista de favoritos.
 *
 * Devuelve un `Flow`: cada vez que se añade o quita un favorito, emite la lista nueva.
 */
class GetFavoritesStreamUseCase(
    private val favoriteRepository: FavoriteRepository,
) {
    operator fun invoke(): Flow<List<Character>> =
        favoriteRepository.getFavoritesStream()
}
