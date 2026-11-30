package com.example.practicekmpaplication.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme(
    primary = PortalGreen,
    primaryContainer = PortalGreenContainer,
    onPrimaryContainer = OnPortalGreenContainer,
    secondary = MortyYellow,
)

private val DarkColors = darkColorScheme(
    primary = PortalGreenLight,
    primaryContainer = PortalGreen,
    onPrimaryContainer = PortalGreenContainer,
    secondary = MortyYellowLight,
)

/**
 * Tema Material 3 de la app. Envuelve todas las pantallas (ver `MainActivity`).
 *
 * - Modo claro u oscuro según el sistema.
 * - En Android 12+ usa los colores dinámicos del fondo de pantalla del usuario.
 */
@Composable
fun RickAndMortyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColors
        else -> LightColors
    }

    MaterialTheme(colorScheme = colorScheme, content = content)
}
