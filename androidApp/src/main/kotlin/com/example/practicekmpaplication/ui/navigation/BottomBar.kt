package com.example.practicekmpaplication.ui.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import com.example.practicekmpaplication.R

/** Una pestaña de la barra inferior. */
private data class Tab(
    val route: AppRoute,
    @StringRes val label: Int,
    @DrawableRes val icon: Int,
)

private val tabs = listOf(
    Tab(AppRoute.CharacterList, R.string.tab_characters, R.drawable.ic_list),
    Tab(AppRoute.Favorites, R.string.tab_favorites, R.drawable.ic_favorite),
)

/** ¿Es [destination] una de las pestañas? Se usa para ocultar la barra en el detalle. */
fun isTopLevelDestination(destination: NavDestination?): Boolean =
    tabs.any { tab -> destination.isOn(tab.route) }

/**
 * Barra inferior con las pestañas Personajes y Favoritos.
 *
 * @param currentDestination destino actual, para resaltar la pestaña activa.
 * @param onTabSelected se llama con la ruta de la pestaña pulsada.
 */
@Composable
fun BottomBar(
    currentDestination: NavDestination?,
    onTabSelected: (AppRoute) -> Unit,
) {
    NavigationBar {
        tabs.forEach { tab ->
            NavigationBarItem(
                selected = currentDestination.isOn(tab.route),
                onClick = { onTabSelected(tab.route) },
                icon = { Icon(painterResource(tab.icon), contentDescription = null) },
                label = { Text(stringResource(tab.label)) },
            )
        }
    }
}

/** Compara por tipo de ruta (`hasRoute`) porque las rutas tipadas son clases. */
private fun NavDestination?.isOn(route: AppRoute): Boolean =
    this?.hierarchy?.any { it.hasRoute(route::class) } == true
