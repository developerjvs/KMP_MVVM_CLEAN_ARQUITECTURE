package com.example.practicekmpaplication.fake

import com.example.practicekmpaplication.domain.model.AppError
import com.example.practicekmpaplication.domain.model.AppResult
import com.example.practicekmpaplication.domain.model.Character
import com.example.practicekmpaplication.domain.repository.FavoriteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

/**
 * Doble de test de [FavoriteRepository]. Guarda los favoritos en un `MutableStateFlow`,
 * así se comporta como Room: quien observa recibe la lista nueva en cada cambio.
 */
class FakeFavoriteRepository(
    initial: List<Character> = emptyList(),
) : FavoriteRepository {

    val favorites = MutableStateFlow(initial)

    /** Si no es `null`, las operaciones de escritura y lectura puntual fallan con este error. */
    var error: AppError? = null

    override fun getFavoritesStream(): Flow<List<Character>> = favorites

    override suspend fun getFavorite(id: Int): AppResult<Character?> =
        error?.let { AppResult.Error(it) }
            ?: AppResult.Success(favorites.value.firstOrNull { it.id == id })

    override suspend fun addFavorite(character: Character): AppResult<Unit> {
        error?.let { return AppResult.Error(it) }
        favorites.update { current -> current.filterNot { it.id == character.id } + character }
        return AppResult.Success(Unit)
    }

    override suspend fun removeFavorite(id: Int): AppResult<Unit> {
        error?.let { return AppResult.Error(it) }
        favorites.update { current -> current.filterNot { it.id == id } }
        return AppResult.Success(Unit)
    }
}
