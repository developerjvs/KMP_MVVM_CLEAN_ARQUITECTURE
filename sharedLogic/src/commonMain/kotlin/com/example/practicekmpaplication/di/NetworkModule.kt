package com.example.practicekmpaplication.di

import com.example.practicekmpaplication.data.remote.api.CharacterApi
import com.example.practicekmpaplication.data.remote.api.CharacterApiImpl
import com.example.practicekmpaplication.data.remote.createHttpClient
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

/**
 * Red: el `HttpClient` de Ktor y la API.
 *
 * - `single { }`: una sola instancia para toda la app (el cliente HTTP es caro de crear).
 * - `get()`: Koin busca la dependencia registrada; aquí, el engine de `platformModule`.
 * - `singleOf(::CharacterApiImpl) { bind<CharacterApi>() }`: crea `CharacterApiImpl`
 *   resolviendo su constructor y la registra como `CharacterApi`.
 */
val networkModule = module {
    single { createHttpClient(get()) }
    singleOf(::CharacterApiImpl) { bind<CharacterApi>() }
}
