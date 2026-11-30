package com.example.practicekmpaplication.data.datasource

import com.example.practicekmpaplication.data.local.dao.FavoriteCharacterDao
import com.example.practicekmpaplication.data.local.entity.FavoriteCharacterEntity
import kotlinx.coroutines.flow.Flow

/**
 * Implementación de [FavoriteLocalDataSource] con Room: delega en el DAO.
 */
class FavoriteLocalDataSourceImpl(
    private val favoriteCharacterDao: FavoriteCharacterDao,
) : FavoriteLocalDataSource {

    override fun getFavoritesStream(): Flow<List<FavoriteCharacterEntity>> =
        favoriteCharacterDao.getAllStream()

    override suspend fun getFavorite(id: Int): FavoriteCharacterEntity? =
        favoriteCharacterDao.getById(id)

    override suspend fun saveFavorite(entity: FavoriteCharacterEntity) =
        favoriteCharacterDao.upsert(entity)

    override suspend fun deleteFavorite(id: Int) =
        favoriteCharacterDao.deleteById(id)
}
