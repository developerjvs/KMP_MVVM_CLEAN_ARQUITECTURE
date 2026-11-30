# domain

El **centro** de la arquitectura: describe el negocio de la app sin depender de nada.

- Kotlin puro: prohibido importar Ktor, Room, Koin, Compose o cualquier clase de Android.
- Las otras capas dependen de esta, nunca al revés:

```
ui  →  domain  ←  data
```

| Carpeta | Contenido |
|---|---|
| `model/` | Modelos de negocio (`Character`) y tipos de resultado (`AppResult`, `AppError`) |
| `repository/` | **Interfaces** de repositorio. Sus implementaciones están en `data/repository` |
| `usecase/` | Un caso de uso por acción del usuario, agrupados por pantalla |
