package com.example.practicekmpaplication.ui.navigation

import kotlinx.serialization.Serializable

/**
 * Destinos de navegación de la app (rutas **tipadas**).
 *
 * Cada destino es un objeto o clase `@Serializable`. Navigation Compose lo convierte
 * en ruta, y los argumentos (como el `id` del detalle) viajan con su tipo real, sin
 * construir cadenas tipo `"detail/$id"` a mano.
 */
sealed interface AppRoute {

    /** Pestaña Personajes (destino inicial). */
    @Serializable
    data object CharacterList : AppRoute

    /** Pestaña Favoritos. */
    @Serializable
    data object Favorites : AppRoute

    /** Detalle de un personaje. */
    @Serializable
    data class CharacterDetail(val id: Int) : AppRoute
}
