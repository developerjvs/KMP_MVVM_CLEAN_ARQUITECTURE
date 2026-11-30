package com.example.practicekmpaplication.di

/**
 * Todos los módulos de Koin de la app, en un solo lugar.
 *
 * Cada plataforma arranca Koin con esta lista:
 * - Android: `PracticeApplication` (en `androidApp`).
 * - iOS: `initKoin()` (en `iosMain`).
 */
val appModules = listOf(
    platformModule,
    networkModule,
    databaseModule,
    dataModule,
    domainModule,
    uiModule,
)
