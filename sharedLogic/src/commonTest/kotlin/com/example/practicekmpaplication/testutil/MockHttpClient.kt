package com.example.practicekmpaplication.testutil

import com.example.practicekmpaplication.data.remote.createHttpClient
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.MockRequestHandleScope
import io.ktor.client.request.HttpRequestData
import io.ktor.client.request.HttpResponseData

/**
 * Crea el mismo `HttpClient` que usa la app, pero con un `MockEngine`: en lugar de ir a
 * internet, cada petición la responde [handler]. Permite probar la API sin red.
 */
fun mockHttpClient(
    handler: suspend MockRequestHandleScope.(HttpRequestData) -> HttpResponseData,
): HttpClient = createHttpClient(MockEngine(handler))
