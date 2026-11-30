# androidMain

Código de `sharedLogic` que **solo existe en Android** (los `actual` de Android).

| Archivo | Qué hace |
|---|---|
| `di/PlatformModule.android.kt` | Registra el engine OkHttp y el builder de Room (con `androidContext()`) |
| `data/local/DatabaseBuilder.android.kt` | Builder de Room en la carpeta de bases de datos de la app |
