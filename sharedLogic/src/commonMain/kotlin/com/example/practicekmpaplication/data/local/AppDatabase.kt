package com.example.practicekmpaplication.data.local

import androidx.room3.ConstructedBy
import androidx.room3.Database
import androidx.room3.RoomDatabase
import androidx.room3.RoomDatabaseConstructor
import com.example.practicekmpaplication.data.local.dao.FavoriteCharacterDao
import com.example.practicekmpaplication.data.local.entity.FavoriteCharacterEntity

/**
 * Base de datos Room de la app.
 *
 * - `entities`: las tablas. Hoy solo la de favoritos.
 * - `version`: súbela (y añade una migración) cada vez que cambie el esquema.
 *   El esquema se exporta a `sharedLogic/schemas/` para poder compararlo.
 *
 * Room genera la implementación con KSP para cada plataforma.
 */
@Database(entities = [FavoriteCharacterEntity::class], version = 1)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favoriteCharacterDao(): FavoriteCharacterDao
}

/**
 * Room necesita saber cómo construir la base de datos en cada plataforma sin usar
 * reflexión (en iOS no existe). Este `expect object` lo implementa el propio Room
 * al generar código: no hay que escribir el `actual` a mano.
 */
@Suppress("KotlinNoActualForExpect")
expect object AppDatabaseConstructor : RoomDatabaseConstructor<AppDatabase> {
    override fun initialize(): AppDatabase
}
