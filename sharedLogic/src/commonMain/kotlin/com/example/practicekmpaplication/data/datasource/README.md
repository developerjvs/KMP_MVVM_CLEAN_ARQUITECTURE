# data/datasource

**Fuentes de datos**: una interfaz por origen y su implementación, cada una en su archivo.

| Interfaz | Implementación | Usa |
|---|---|---|
| `CharacterRemoteDataSource` | `CharacterRemoteDataSourceImpl` | `CharacterApi` (Ktor) |
| `FavoriteLocalDataSource` | `FavoriteLocalDataSourceImpl` | `FavoriteCharacterDao` (Room) |

¿Por qué una interfaz más? El repositorio depende de la interfaz, no de Ktor ni de Room.
Así se prueba con fakes (`FakeFavoriteLocalDataSource`) y se puede cambiar la tecnología
sin tocar el repositorio.

Trabajan con DTOs y entidades, y pueden lanzar excepciones: el repositorio las captura.
