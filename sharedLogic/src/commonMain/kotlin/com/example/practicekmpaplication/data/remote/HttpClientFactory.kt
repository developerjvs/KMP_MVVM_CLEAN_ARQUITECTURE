package com.example.practicekmpaplication.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

/** URL base de la API. Las peticiones usan rutas relativas: `get("character")`. */
const val RICK_AND_MORTY_BASE_URL = "https://rickandmortyapi.com/api/"

/**
 * Crea y configura el cliente HTTP de Ktor.
 *
 * El **engine** (el motor que hace la conexión real) depende de la plataforma:
 * OkHttp en Android y Darwin en iOS. Llega como parámetro desde `PlatformModule`;
 * en los tests se pasa un `MockEngine` que responde sin red.
 */
fun createHttpClient(engine: HttpClientEngine): HttpClient = HttpClient(engine) {
    // Las respuestas 4xx y 5xx lanzan excepción; ErrorMapper las traduce a AppError.
    expectSuccess = true

    // Convierte el JSON en DTOs (y al revés) con kotlinx.serialization.
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }

    install(HttpTimeout) {
        requestTimeoutMillis = 15_000
    }

    install(Logging) {
        level = LogLevel.INFO
    }

    defaultRequest {
        url(RICK_AND_MORTY_BASE_URL)
    }
}
