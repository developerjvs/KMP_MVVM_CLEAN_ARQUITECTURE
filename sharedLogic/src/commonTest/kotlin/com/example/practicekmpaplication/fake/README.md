# fake

Implementaciones simples, en memoria, de las interfaces de la app. Una por archivo,
con el prefijo `Fake`.

| Fake | Sustituye a |
|---|---|
| `FakeCharacterRepository` | `CharacterRepository` |
| `FakeFavoriteRepository` | `FavoriteRepository` |
| `FakeCharacterRemoteDataSource` | `CharacterRemoteDataSource` |
| `FakeFavoriteLocalDataSource` | `FavoriteLocalDataSource` |

Todos permiten simular fallos con su propiedad `error` o `exception`.
