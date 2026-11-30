# data/local

Base de datos local con **Room 3** (`androidx.room3`). Solo guarda los favoritos.

| Elemento | Qué es |
|---|---|
| `AppDatabase.kt` | Declara la base de datos: tablas, versión y DAOs |
| `DatabaseFactory.kt` | `createDatabase()`: configuración común (driver SQLite y dispatcher) |
| `dao/` | Consultas SQL |
| `entity/` | Tablas |

La **ruta del archivo** depende de la plataforma, por eso el builder se crea en
`androidMain` y en `iosMain` (`getDatabaseBuilder`), y Koin lo une en `PlatformModule`.

Room genera el código con KSP al compilar (configurado en `sharedLogic/build.gradle.kts`)
y exporta el esquema a `sharedLogic/schemas/`.
