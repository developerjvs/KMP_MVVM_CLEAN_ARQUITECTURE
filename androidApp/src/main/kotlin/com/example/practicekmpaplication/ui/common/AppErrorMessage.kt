package com.example.practicekmpaplication.ui.common

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.practicekmpaplication.R
import com.example.practicekmpaplication.domain.model.AppError

/**
 * Traduce un [AppError] (que viene del ViewModel compartido) a un texto de `strings.xml`.
 *
 * El ViewModel no conoce los textos: solo dice **qué** error hubo. Cada plataforma
 * decide **cómo** contarlo. Si añades un caso a `AppError`, el `when` obliga a darle texto.
 */
@Composable
fun AppError.toMessage(): String = when (this) {
    AppError.Network -> stringResource(R.string.error_network)
    AppError.NotFound -> stringResource(R.string.error_not_found)
    is AppError.Http -> stringResource(R.string.error_http, code)
    AppError.Database -> stringResource(R.string.error_database)
    is AppError.Unknown -> stringResource(R.string.error_unknown)
}
