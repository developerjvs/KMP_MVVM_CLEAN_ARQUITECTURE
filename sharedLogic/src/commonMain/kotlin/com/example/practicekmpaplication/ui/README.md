# ui (sharedLogic)

La parte **compartida** de la capa `ui`: ViewModels y `UiState` (patrón MVVM).
Las pantallas que los dibujan están en cada plataforma:

| Plataforma | Pantallas |
|---|---|
| Android | `androidApp/…/ui/<feature>/` con Jetpack Compose |
| iOS | `iosApp` con SwiftUI (fase futura) |

Por eso aquí no hay nada de Android ni de Compose: solo Kotlin, corrutinas y el
`ViewModel` multiplataforma de `androidx.lifecycle`.

| Carpeta | Contenido |
|---|---|
| `characterlist/` | `CharacterListViewModel`, `CharacterListUiState` |
| `characterdetail/` | `CharacterDetailViewModel`, `CharacterDetailUiState` |
| `favorites/` | `FavoritesViewModel`, `FavoritesUiState` |

## Flujo unidireccional de datos

```
            acciones (retry(), onFavoriteClick())
Pantalla ───────────────────────────────────────▶ ViewModel ──▶ casos de uso
    ▲                                                 │
    └──────────── uiState: StateFlow<UiState> ────────┘
```

- El ViewModel expone **un único** `uiState` de solo lectura (`asStateFlow()`).
- La pantalla no decide nada: dibuja el estado y avisa de lo que hace el usuario.
- Los eventos de una sola vez (un error al guardar un favorito) viven en el estado y
  la pantalla los marca como consumidos (`onFavoriteErrorShown()`).
- El ViewModel usa casos de uso, nunca repositorios.
