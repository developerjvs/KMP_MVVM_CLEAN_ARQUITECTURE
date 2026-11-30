package com.example.practicekmpaplication.ui

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.practicekmpaplication.ui.navigation.AppNavHost
import com.example.practicekmpaplication.ui.navigation.BottomBar
import com.example.practicekmpaplication.ui.navigation.isTopLevelDestination

/**
 * Raíz de la interfaz Android: barra inferior + navegación.
 *
 * - La barra inferior solo se ve en las pestañas, no en el detalle.
 * - Al cambiar de pestaña se guarda y restaura el estado de cada una
 *   (`saveState` / `restoreState`), como en las apps de Google.
 */
@Composable
fun RickAndMortyApp() {
    val navController = rememberNavController()
    val currentDestination = navController.currentBackStackEntryAsState().value?.destination

    Scaffold(
        // Cada pantalla gestiona sus propios márgenes del sistema con su Scaffold.
        contentWindowInsets = WindowInsets(0),
        bottomBar = {
            if (isTopLevelDestination(currentDestination)) {
                BottomBar(
                    currentDestination = currentDestination,
                    onTabSelected = { route ->
                        navController.navigate(route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                )
            }
        },
    ) { padding ->
        AppNavHost(
            navController = navController,
            // consumeWindowInsets evita que las pantallas vuelvan a sumar el margen
            // inferior que ya ocupa la barra.
            modifier = Modifier
                .padding(padding)
                .consumeWindowInsets(padding),
        )
    }
}
