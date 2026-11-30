package com.example.practicekmpaplication.data.datasource

import com.example.practicekmpaplication.data.local.entity.FavoriteCharacterEntity
import kotlinx.coroutines.flow.Flow

/**
 * Fuente de datos local de favoritos.
 *
 * El repositorio depende de esta interfaz y no de Room: en los tests se sustituye por
 * `FakeFavoriteLocalDataSource` sin necesidad de una base de datos real.
 */
interface FavoriteLocalDataSource {

    fun getFavoritesStream(): Flow<List<FavoriteCharacterEntity>>

    suspend fun getFavorite(id: Int): FavoriteCharacterEntity?

    suspend fun saveFavorite(entity: FavoriteCharacterEntity)

    suspend fun deleteFavorite(id: Int)
}
