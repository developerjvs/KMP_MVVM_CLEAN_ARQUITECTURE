package com.example.practicekmpaplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.jetbrains.compose.resources.painterResource
import practicekmpaplication.sharedui.generated.resources.Res
import practicekmpaplication.sharedui.generated.resources.compose_multiplatform

/**
 * Pantalla de ejemplo de Compose Multiplatform. **No se usa en esta plantilla**:
 * cada plataforma tiene su propia interfaz (ver `sharedUI/README.md`).
 * Aquí iría el punto de entrada si algún día se comparte la interfaz.
 */
@Composable
@Preview
fun App() {
    MaterialTheme {
        Column(
            modifier = Modifier.safeContentPadding().fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Image(painterResource(Res.drawable.compose_multiplatform), null)
            Text("Interfaz compartida (sin uso)")
        }
    }
}
