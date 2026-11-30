package com.example.practicekmpaplication.data.local.dao

import androidx.room3.Dao
import androidx.room3.Query
import androidx.room3.Upsert
import com.example.practicekmpaplication.data.local.entity.FavoriteCharacterEntity
import kotlinx.coroutines.flow.Flow

/**
 * **DAO** (Data Access Object): las consultas SQL a la tabla de favoritos.
 *
 * Solo se escribe la interfaz; Room genera la implementación con KSP al compilar.
 * - Las funciones `suspend` se ejecutan una vez.
 * - Las que devuelven `Flow` emiten de nuevo cada vez que cambia la tabla.
 */
@Dao
interface FavoriteCharacterDao {

    @Query("SELECT * FROM favorite_characters ORDER BY name")
    fun getAllStream(): Flow<List<FavoriteCharacterEntity>>

    @Query("SELECT * FROM favorite_characters WHERE id = :id")
    suspend fun getById(id: Int): FavoriteCharacterEntity?

    /** Inserta la fila o la actualiza si ya existía (insert + update = upsert). */
    @Upsert
    suspend fun upsert(entity: FavoriteCharacterEntity)

    @Query("DELETE FROM favorite_characters WHERE id = :id")
    suspend fun deleteById(id: Int)
}
