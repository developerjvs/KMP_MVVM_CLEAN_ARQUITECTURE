package com.example.practicekmpaplication.data.mapper

import androidx.sqlite.SQLiteException
import com.example.practicekmpaplication.domain.model.AppError
import com.example.practicekmpaplication.domain.model.AppResult
import io.ktor.client.plugins.ResponseException
import io.ktor.http.HttpStatusCode
import kotlinx.io.IOException
import kotlin.coroutines.cancellation.CancellationException

/**
 * Traduce una excepción técnica a un [AppError] que el resto de la app entiende.
 *
 * - Errores de conexión (`IOException`, incluye el timeout de Ktor) → [AppError.Network]
 * - Respuesta 404 → [AppError.NotFound]
 * - Otra respuesta HTTP de error → [AppError.Http]
 * - Error de SQLite (Room) → [AppError.Database]
 * - Cualquier otra cosa → [AppError.Unknown]
 *
 * Nota: en iOS, el engine Darwin lanza sus propias excepciones de red, que hoy
 * acaban como [AppError.Unknown]. Se puede afinar cuando se haga la parte de iOS.
 */
fun Throwable.toAppError(): AppError = when (this) {
    is ResponseException -> when (response.status) {
        HttpStatusCode.NotFound -> AppError.NotFound
        else -> AppError.Http(response.status.value)
    }
    is IOException -> AppError.Network
    is SQLiteException -> AppError.Database
    else -> AppError.Unknown(this)
}

/**
 * Ejecuta [block] y devuelve su resultado envuelto en un [AppResult].
 *
 * Es el único sitio donde se capturan excepciones: los repositorios lo usan para que
 * ninguna excepción salga de la capa `data`.
 *
 * `CancellationException` se relanza siempre: es la forma en que las corrutinas se
 * cancelan (por ejemplo, al cerrar una pantalla) y capturarla rompería ese mecanismo.
 */
suspend inline fun <T> safeCall(block: () -> T): AppResult<T> =
    try {
        AppResult.Success(block())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Throwable) {
        AppResult.Error(e.toAppError())
    }
