# data/remote/dto

**DTOs** (Data Transfer Objects): copian la forma del JSON de la API.

| Archivo | JSON que representa |
|---|---|
| `CharacterResponseDto.kt` | Respuesta de `/character`: `{ "info": …, "results": [ … ] }` |
| `CharacterDto.kt` | Un personaje |
| `LocationDto.kt` | Un lugar (`origin` y `location`): `{ "name": …, "url": … }` |

- Llevan `@Serializable` para que kotlinx.serialization los cree desde el JSON.
- `@SerialName("image")` permite que el campo Kotlin se llame distinto (`imageUrl`).
- No salen de `data`: se convierten a `Character` en `data/mapper`.
