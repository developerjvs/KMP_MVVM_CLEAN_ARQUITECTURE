package com.example.practicekmpaplication.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.practicekmpaplication.ui.characterdetail.CharacterDetailRoute
import com.example.practicekmpaplication.ui.characterlist.CharacterListRoute
import com.example.practicekmpaplication.ui.favorites.FavoritesRoute

/**
 * El **grafo de navegación**: qué pantalla se dibuja para cada [AppRoute].
 *
 * Es el único sitio que usa el `NavController`. Las pantallas reciben lambdas
 * (`onCharacterClick`, `onBack`), así no dependen de la navegación y se pueden
 * reutilizar y previsualizar.
 */
@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    val openDetail: (Int) -> Unit = { id -> navController.navigate(AppRoute.CharacterDetail(id)) }

    NavHost(
        navController = navController,
        startDestination = AppRoute.CharacterList,
        modifier = modifier,
    ) {
        composable<AppRoute.CharacterList> {
            CharacterListRoute(onCharacterClick = openDetail)
        }
        composable<AppRoute.Favorites> {
            FavoritesRoute(onCharacterClick = openDetail)
        }
        composable<AppRoute.CharacterDetail> { backStackEntry ->
            // toRoute() recupera el objeto de la ruta con sus argumentos ya tipados.
            val route = backStackEntry.toRoute<AppRoute.CharacterDetail>()
            CharacterDetailRoute(
                characterId = route.id,
                onBack = { navController.popBackStack() },
            )
        }
    }
}
