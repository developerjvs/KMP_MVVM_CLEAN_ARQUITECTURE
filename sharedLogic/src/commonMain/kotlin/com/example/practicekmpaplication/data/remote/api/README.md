# data/remote/api

Los **endpoints** de la API. Cada función es una petición HTTP.

| Archivo | Qué es |
|---|---|
| `CharacterApi.kt` | Interfaz con las peticiones de personajes |
| `CharacterApiImpl.kt` | Implementación con Ktor (`httpClient.get("character")`) |

Devuelven DTOs y **lanzan excepciones** si algo falla; el repositorio las convierte en
`AppResult` con `safeCall`.
