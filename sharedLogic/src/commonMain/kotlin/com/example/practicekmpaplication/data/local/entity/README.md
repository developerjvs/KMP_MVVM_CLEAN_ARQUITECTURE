# data/local/entity

**Entidades** de Room: cada clase `@Entity` es una tabla y cada propiedad una columna.

| Archivo | Tabla |
|---|---|
| `FavoriteCharacterEntity.kt` | `favorite_characters`: los personajes favoritos, con todos los campos del detalle |

Si cambias una entidad, sube la `version` de `AppDatabase` y añade una migración.
