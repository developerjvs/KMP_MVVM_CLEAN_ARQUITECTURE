# data

Implementa lo que `domain` declara: **de dónde salen los datos** y cómo se guardan.
Es la única capa que conoce Ktor, Room, JSON o SQL.

| Carpeta | Contenido |
|---|---|
| `remote/` | API REST con Ktor: cliente HTTP, endpoints y DTOs |
| `local/` | Base de datos Room: `AppDatabase`, DAO y entidades |
| `datasource/` | Interfaces de cada fuente de datos y sus implementaciones |
| `mapper/` | Conversiones DTO/Entity ↔ modelo de dominio, y excepción → `AppError` |
| `repository/` | Implementaciones de los repositorios de `domain` (`…Impl`) |

Cadena de dependencias, de fuera hacia dentro:

```
CharacterApi ← CharacterRemoteDataSource ← CharacterRepositoryImpl ⇢ CharacterRepository (domain)
FavoriteCharacterDao ← FavoriteLocalDataSource ← FavoriteRepositoryImpl ⇢ FavoriteRepository (domain)
```

Reglas:

- Las excepciones **no salen** de aquí: los repositorios devuelven `AppResult` usando `safeCall`.
- Hacia fuera solo salen modelos de dominio (`Character`), nunca DTOs ni entidades.
- Las implementaciones se llaman como su interfaz más `Impl`.
