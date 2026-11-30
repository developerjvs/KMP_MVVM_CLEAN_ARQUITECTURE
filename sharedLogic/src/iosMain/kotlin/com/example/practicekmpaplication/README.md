# iosMain

Código de `sharedLogic` que **solo existe en iOS** (los `actual` de iOS).

| Archivo | Qué hace |
|---|---|
| `di/PlatformModule.ios.kt` | Registra el engine Darwin y el builder de Room |
| `di/KoinIos.kt` | `initKoin()`: arranca Koin desde Swift |
| `data/local/DatabaseBuilder.ios.kt` | Builder de Room en la carpeta Documents |

Aviso: este código no se puede compilar en Windows. Hay que verificarlo en un Mac.
