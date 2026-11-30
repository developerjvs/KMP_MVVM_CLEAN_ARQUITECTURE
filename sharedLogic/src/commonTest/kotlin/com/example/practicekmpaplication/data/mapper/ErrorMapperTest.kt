package com.example.practicekmpaplication.data.mapper

import com.example.practicekmpaplication.data.remote.api.CharacterApiImpl
import com.example.practicekmpaplication.domain.model.AppError
import com.example.practicekmpaplication.domain.model.AppResult
import com.example.practicekmpaplication.testutil.mockHttpClient
import io.ktor.client.engine.mock.respondError
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.test.runTest
import kotlinx.io.IOException
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

/**
 * Tests de `toAppError()` y `safeCall` (ErrorMapper.kt). Las respuestas HTTP de error las simula un `MockEngine` de Ktor.
 */
class ErrorMapperTest {

    private fun apiRespondingWith(status: HttpStatusCode) =
        CharacterApiImpl(mockHttpClient { respondError(status) })

    @Test
    fun safeCall_devuelve_Success_si_no_hay_excepcion() = runTest {
        assertEquals(AppResult.Success(42), safeCall { 42 })
    }

    @Test
    fun una_IOException_es_un_error_de_red() = runTest {
        val result = safeCall { throw IOException("sin conexión") }

        assertEquals(AppResult.Error(AppError.Network), result)
    }

    @Test
    fun un_404_es_NotFound() = runTest {
        val result = safeCall { apiRespondingWith(HttpStatusCode.NotFound).getCharacter(9999) }

        assertEquals(AppResult.Error(AppError.NotFound), result)
    }

    @Test
    fun otro_codigo_HTTP_conserva_el_codigo() = runTest {
        val result = safeCall { apiRespondingWith(HttpStatusCode.InternalServerError).getCharacters() }

        assertEquals(AppResult.Error(AppError.Http(500)), result)
    }

    @Test
    fun cualquier_otra_excepcion_es_Unknown() = runTest {
        val result = safeCall { error("inesperado") }

        assertIs<AppResult.Error>(result)
        assertIs<AppError.Unknown>(result.error)
    }
}
