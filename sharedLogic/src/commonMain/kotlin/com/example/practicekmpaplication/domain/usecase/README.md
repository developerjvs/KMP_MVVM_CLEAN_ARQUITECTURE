# domain/usecase

Un **caso de uso** es una acción del usuario: una clase con una sola función pública,
`operator fun invoke()`, que se llama como si fuera una función: `getCharacters()`.

Reglas:

- El ViewModel solo usa casos de uso, **nunca** un repositorio.
- Existen aunque solo deleguen: así añadir lógica después no cambia el ViewModel.
- Si hay que combinar varios repositorios, se hace aquí (ver `GetCharacterDetailUseCase`).
- Se agrupan en una carpeta por pantalla, en minúsculas y sin separadores.

| Carpeta | Casos de uso |
|---|---|
| `characterlist/` | `GetCharactersUseCase` |
| `characterdetail/` | `GetCharacterDetailUseCase` |
| `favorites/` | `GetFavoritesStreamUseCase`, `GetFavoriteIdsStreamUseCase`, `ToggleFavoriteUseCase` |

Koin los registra con `factoryOf` en `di/DomainModule.kt`: se crea uno nuevo cada vez.
