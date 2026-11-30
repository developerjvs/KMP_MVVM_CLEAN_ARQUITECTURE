# domain/model

Modelos con los que trabaja toda la app. No llevan anotaciones de JSON ni de Room.

| Archivo | Qué es |
|---|---|
| `Character.kt` | Un personaje de Rick and Morty |
| `CharacterStatus.kt` | Enum con el estado vital (vivo, muerto, desconocido) |
| `AppResult.kt` | Éxito con datos o error. Sustituye a las excepciones entre capas |
| `AppError.kt` | Los errores que la app distingue (red, no encontrado, base de datos…) |

Cada capa tiene su propio modelo: `CharacterDto` (API) y `FavoriteCharacterEntity`
(Room) se convierten a `Character` en `data/mapper`.
