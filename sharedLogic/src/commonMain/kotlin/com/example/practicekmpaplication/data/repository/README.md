# data/repository

**Implementaciones** de los repositorios declarados en `domain/repository`.

| Archivo | Implementa | Fuente |
|---|---|---|
| `CharacterRepositoryImpl.kt` | `CharacterRepository` | `CharacterRemoteDataSource` (API) |
| `FavoriteRepositoryImpl.kt` | `FavoriteRepository` | `FavoriteLocalDataSource` (Room) |

Qué hace un repositorio:

1. Llama a su fuente de datos.
2. Convierte DTOs o entidades a modelos de dominio con los mappers.
3. Captura las excepciones con `safeCall` y devuelve `AppResult`.
4. Ejecuta el trabajo en el dispatcher que recibe (`ioDispatcher`), inyectado por Koin.
