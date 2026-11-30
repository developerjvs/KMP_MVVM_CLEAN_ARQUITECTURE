package com.example.practicekmpaplication.di

import org.koin.core.context.startKoin

/**
 * Punto de entrada de Koin en iOS. Desde Swift se llamará al arrancar la app:
 *
 * ```swift
 * init() { KoinIosKt.doInitKoin() }
 * ```
 *
 * (Kotlin añade el prefijo `do` a las funciones que empiezan por `init`.)
 * Queda preparado para la fase de iOS; hoy la app SwiftUI aún no lo llama.
 */
fun initKoin() {
    startKoin {
        modules(appModules)
    }
}
