# ui/navigation

Navegación con **Navigation Compose** y rutas tipadas (`@Serializable`).

| Archivo | Qué es |
|---|---|
| `AppRoute.kt` | Los destinos: lista, favoritos y detalle (con su `id`) |
| `AppNavHost.kt` | El grafo: qué pantalla corresponde a cada ruta. Único sitio que usa el `NavController` |
| `BottomBar.kt` | Barra inferior con las pestañas Personajes y Favoritos |

Ir al detalle: `navController.navigate(AppRoute.CharacterDetail(id))`.
Leer el argumento: `backStackEntry.toRoute<AppRoute.CharacterDetail>().id`.
