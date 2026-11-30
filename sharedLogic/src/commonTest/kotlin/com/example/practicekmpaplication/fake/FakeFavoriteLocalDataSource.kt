package com.example.practicekmpaplication.fake

import com.example.practicekmpaplication.data.datasource.FavoriteLocalDataSource
import com.example.practicekmpaplication.data.local.entity.FavoriteCharacterEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

/**
 * Doble de test de [FavoriteLocalDataSource]: una "tabla" en memoria que se comporta
 * como Room (el `Flow` emite en cada cambio) y puede lanzar excepciones.
 */
class FakeFavoriteLocalDataSource : FavoriteLocalDataSource {

    val entities = MutableStateFlow<List<FavoriteCharacterEntity>>(emptyList())

    /** Si no es `null`, las operaciones puntuales lanzan esta excepción. */
    var exception: Throwable? = null

    override fun getFavoritesStream(): Flow<List<FavoriteCharacterEntity>> = entities

    override suspend fun getFavorite(id: Int): FavoriteCharacterEntity? {
        exception?.let { throw it }
        return entities.value.firstOrNull { it.id == id }
    }

    override suspend fun saveFavorite(entity: FavoriteCharacterEntity) {
        exception?.let { throw it }
        entities.update { current -> current.filterNot { it.id == entity.id } + entity }
    }

    override suspend fun deleteFavorite(id: Int) {
        exception?.let { throw it }
        entities.update { current -> current.filterNot { it.id == id } }
    }
}
