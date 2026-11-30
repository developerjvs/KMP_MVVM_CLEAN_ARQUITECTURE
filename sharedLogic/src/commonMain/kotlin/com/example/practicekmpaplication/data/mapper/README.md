# data/mapper

Funciones de extensión que **convierten** entre modelos de capas distintas.

| Archivo | Conversiones |
|---|---|
| `CharacterMapper.kt` | `CharacterDto.toDomain()`, `FavoriteCharacterEntity.toDomain()`, `Character.toEntity()` |
| `ErrorMapper.kt` | `Throwable.toAppError()` y `safeCall { }`, que convierte excepciones en `AppResult` |

Cada capa tiene su modelo aunque hoy los campos se parezcan: si la API cambia un
campo, solo se toca el DTO y su mapper, no toda la app.
