package com.example.practicekmpaplication.domain.model

/**
 * Resultado de una operación puntual: o bien un éxito con datos, o bien un [AppError].
 *
 * Sustituye a las excepciones entre capas. La capa `data` captura las excepciones y
 * devuelve un `AppResult`; `domain` lo propaga o lo transforma, y el ViewModel hace un
 * `when` sobre él para construir el estado de la pantalla.
 *
 * Se usa en lugar de `kotlin.Result` porque permite errores tipados ([AppError]).
 */
sealed interface AppResult<out T> {
    data class Success<T>(val data: T) : AppResult<T>
    data class Error(val error: AppError) : AppResult<Nothing>
}

/** Transforma el dato de un éxito y deja pasar el error sin tocarlo. */
inline fun <T, R> AppResult<T>.map(transform: (T) -> R): AppResult<R> = when (this) {
    is AppResult.Success -> AppResult.Success(transform(data))
    is AppResult.Error -> this
}
