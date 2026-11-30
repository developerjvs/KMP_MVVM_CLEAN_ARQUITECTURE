package com.example.practicekmpaplication.di

import org.koin.core.module.Module

/**
 * Dependencias que cada plataforma crea a su manera (`expect` aquí, `actual` en
 * `androidMain` e `iosMain`):
 *
 * - `HttpClientEngine`: OkHttp en Android, Darwin en iOS.
 * - `RoomDatabase.Builder<AppDatabase>`: la ruta del archivo es distinta en cada sistema.
 *
 * Así el resto de módulos se escribe una sola vez en `commonMain`.
 */
expect val platformModule: Module
