package com.example.practicekmpaplication.domain.usecase.favorites

import com.example.practicekmpaplication.domain.model.Character
import com.example.practicekmpaplication.domain.repository.FavoriteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Caso de uso: observar los ids de los favoritos.
 *
 * La lista y el detalle solo necesitan saber **si** un personaje es favorito para
 * pintar el corazón lleno o vacío; un `Set` de ids responde a eso de forma directa.
 */
class GetFavoriteIdsStreamUseCase(
    private val favoriteRepository: FavoriteRepository,
) {
    operator fun invoke(): Flow<Set<Int>> =
        favoriteRepository.getFavoritesStream().map { favorites ->
            favorites.map(Character::id).toSet()
        }
}
