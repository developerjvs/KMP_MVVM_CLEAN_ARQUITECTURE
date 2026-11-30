# ui (androidApp)

La parte **Android** de la capa `ui`: pantallas Compose. Los ViewModels y `UiState`
que usan están en `sharedLogic/…/ui/` (mismo nombre de carpeta por feature).

| Elemento | Qué es |
|---|---|
| `RickAndMortyApp.kt` | Raíz: `Scaffold` con barra inferior y el grafo de navegación |
| `theme/` | Colores y tema Material 3 |
| `navigation/` | Rutas, `NavHost` y barra inferior |
| `components/` | Composables reutilizables, sin ViewModel |
| `common/` | Traducciones de modelos a textos (`AppError` → mensaje) |
| `characterlist/`, `characterdetail/`, `favorites/` | Una pantalla por carpeta |

Cada pantalla se divide en dos funciones:

- `XRoute`: pide el ViewModel a Koin (`koinViewModel()`), observa `uiState` con
  `collectAsStateWithLifecycle()` y conecta las acciones.
- `XScreen`: sin estado; recibe `uiState` y lambdas. Es la que se previsualiza (`@Preview`).

Las pantallas reciben la navegación como lambdas, nunca el `NavController`.
