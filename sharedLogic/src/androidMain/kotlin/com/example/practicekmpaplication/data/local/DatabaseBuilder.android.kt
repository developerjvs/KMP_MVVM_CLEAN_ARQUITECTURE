package com.example.practicekmpaplication.data.local

import android.content.Context
import androidx.room3.Room
import androidx.room3.RoomDatabase

/**
 * Android: crea el builder de Room con la ruta de bases de datos de la app.
 * Necesita un `Context`, que aporta Koin con `androidContext()` (ver `PlatformModule.android.kt`).
 */
fun getDatabaseBuilder(context: Context): RoomDatabase.Builder<AppDatabase> {
    val appContext = context.applicationContext
    val dbFile = appContext.getDatabasePath(DATABASE_NAME)
    return Room.databaseBuilder<AppDatabase>(
        context = appContext,
        name = dbFile.absolutePath,
    )
}
