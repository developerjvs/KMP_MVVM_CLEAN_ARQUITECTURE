package com.example.practicekmpaplication.di

import com.example.practicekmpaplication.data.local.getDatabaseBuilder
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.darwin.Darwin
import org.koin.dsl.module

/**
 * iOS: motor HTTP Darwin (usa `NSURLSession`) y builder de Room en la carpeta Documents.
 *
 * Aviso: no se ha podido compilar en Windows; verificar en un Mac.
 */
actual val platformModule = module {
    single<HttpClientEngine> { Darwin.create() }
    single { getDatabaseBuilder() }
}
