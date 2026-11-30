package com.example.practicekmpaplication.data.local

import androidx.room3.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO

/** Nombre del archivo de la base de datos en el dispositivo. */
const val DATABASE_NAME = "rick_and_morty.db"

/**
 * Termina de configurar la base de datos y la crea.
 *
 * El `builder` llega de cada plataforma porque la **ruta del archivo** es distinta en
 * Android y en iOS (`getDatabaseBuilder` en `androidMain` e `iosMain`). Lo común se
 * configura aquí:
 * - `BundledSQLiteDriver`: SQLite incluido en la app, igual en ambas plataformas.
 * - `Dispatchers.IO`: las consultas se ejecutan fuera del hilo principal.
 */
fun createDatabase(builder: RoomDatabase.Builder<AppDatabase>): AppDatabase =
    builder
        .setDriver(BundledSQLiteDriver())
        .setQueryCoroutineContext(Dispatchers.IO)
        .build()
