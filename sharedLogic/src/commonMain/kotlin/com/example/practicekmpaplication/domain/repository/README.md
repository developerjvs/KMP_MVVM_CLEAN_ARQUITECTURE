# domain/repository

**Interfaces** de repositorio: lo que el dominio necesita, sin decir cómo se consigue.

| Archivo | Implementación (en `data/repository`) | Fuente |
|---|---|---|
| `CharacterRepository.kt` | `CharacterRepositoryImpl` | API REST (Ktor) |
| `FavoriteRepository.kt` | `FavoriteRepositoryImpl` | Base de datos (Room) |

Gracias a la interfaz, los tests usan fakes (`FakeCharacterRepository`) y la fuente de
datos se puede cambiar sin tocar el dominio ni la interfaz de usuario.

Koin une cada interfaz con su implementación en `di/DataModule.kt`.
