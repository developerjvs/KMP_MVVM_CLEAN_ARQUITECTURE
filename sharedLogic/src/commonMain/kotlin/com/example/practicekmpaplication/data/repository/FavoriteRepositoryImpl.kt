package com.example.practicekmpaplication.data.repository

import com.example.practicekmpaplication.data.datasource.FavoriteLocalDataSource
import com.example.practicekmpaplication.data.mapper.safeCall
import com.example.practicekmpaplication.data.mapper.toDomain
import com.example.practicekmpaplication.data.mapper.toEntity
import com.example.practicekmpaplication.domain.model.AppResult
import com.example.practicekmpaplication.domain.model.Character
import com.example.practicekmpaplication.domain.repository.FavoriteRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

/**
 * Implementación de [FavoriteRepository] (declarado en `domain`) sobre la base de datos.
 *
 * Convierte entre `Character` (dominio) y `FavoriteCharacterEntity` (Room) y envuelve
 * las operaciones puntuales en `safeCall` para devolver [AppResult].
 */
class FavoriteRepositoryImpl(
    private val localDataSource: FavoriteLocalDataSource,
    private val ioDispatcher: CoroutineDispatcher,
) : FavoriteRepository {

    override fun getFavoritesStream(): Flow<List<Character>> =
        localDataSource.getFavoritesStream()
            .map { entities -> entities.map { it.toDomain() } }
            .flowOn(ioDispatcher)

    override suspend fun getFavorite(id: Int): AppResult<Character?> =
        withContext(ioDispatcher) {
            safeCall { localDataSource.getFavorite(id)?.toDomain() }
        }

    override suspend fun addFavorite(character: Character): AppResult<Unit> =
        withContext(ioDispatcher) {
            safeCall { localDataSource.saveFavorite(character.toEntity()) }
        }

    override suspend fun removeFavorite(id: Int): AppResult<Unit> =
        withContext(ioDispatcher) {
            safeCall { localDataSource.deleteFavorite(id) }
        }
}
