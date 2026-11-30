package com.example.practicekmpaplication.di

import com.example.practicekmpaplication.data.local.AppDatabase
import com.example.practicekmpaplication.data.local.createDatabase
import org.koin.dsl.module

/**
 * Base de datos: crea `AppDatabase` (una sola vez) a partir del builder de la
 * plataforma y expone su DAO para que se pueda inyectar.
 */
val databaseModule = module {
    single { createDatabase(get()) }
    single { get<AppDatabase>().favoriteCharacterDao() }
}
