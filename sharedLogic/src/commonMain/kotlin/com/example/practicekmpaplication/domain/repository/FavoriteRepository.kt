package com.example.practicekmpaplication.domain.repository

import com.example.practicekmpaplication.domain.model.AppResult
import com.example.practicekmpaplication.domain.model.Character
import kotlinx.coroutines.flow.Flow

/**
 * Contrato para guardar y leer los personajes favoritos.
 *
 * La implementación (`FavoriteRepositoryImpl`) usa Room, pero el dominio no lo sabe.
 */
interface FavoriteRepository {

    /**
     * Flujo con los favoritos guardados. Emite de nuevo cada vez que cambian,
     * así la pantalla se actualiza sola.
     */
    fun getFavoritesStream(): Flow<List<Character>>

    /** Devuelve el favorito guardado con ese [id], o `null` si no es favorito. */
    suspend fun getFavorite(id: Int): AppResult<Character?>

    /** Guarda [character] como favorito. */
    suspend fun addFavorite(character: Character): AppResult<Unit>

    /** Quita de favoritos el personaje con ese [id]. */
    suspend fun removeFavorite(id: Int): AppResult<Unit>
}
