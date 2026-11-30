package com.example.practicekmpaplication.domain.model

/**
 * Errores que la app sabe distinguir.
 *
 * La capa `data` traduce cada excepción técnica (de Ktor, de Room…) a uno de estos
 * casos con `ErrorMapper`. La interfaz de cada plataforma elige el texto que muestra
 * para cada uno.
 *
 * Añadir un caso nuevo está permitido; acuérdate de darle texto en la interfaz.
 */
sealed interface AppError {
    /** Sin conexión, tiempo de espera agotado, etc. */
    data object Network : AppError

    /** El recurso pedido no existe (HTTP 404). */
    data object NotFound : AppError

    /** El servidor respondió con otro código de error HTTP. */
    data class Http(val code: Int) : AppError

    /** Falló la base de datos local. */
    data object Database : AppError

    /** Cualquier otro error inesperado. */
    data class Unknown(val cause: Throwable? = null) : AppError
}
