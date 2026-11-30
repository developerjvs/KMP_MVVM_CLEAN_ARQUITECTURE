package com.example.practicekmpaplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.practicekmpaplication.ui.RickAndMortyApp
import com.example.practicekmpaplication.ui.theme.RickAndMortyTheme

/**
 * La única Activity de la app. Solo aplica el tema y dibuja [RickAndMortyApp];
 * la navegación entre pantallas la hace Navigation Compose, no Activities.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge() // dibuja detrás de las barras del sistema
        super.onCreate(savedInstanceState)

        setContent {
            RickAndMortyTheme {
                RickAndMortyApp()
            }
        }
    }
}
