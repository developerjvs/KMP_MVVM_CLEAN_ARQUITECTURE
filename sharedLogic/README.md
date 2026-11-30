# sharedLogic

Código **compartido** entre Android e iOS. No usa Compose: cada plataforma dibuja
su propia interfaz sobre estos ViewModels.

| Carpeta | Contenido |
|---|---|
| `src/commonMain` | Todo el código común: `data`, `domain`, `di`, `ui` |
| `src/androidMain` | Solo Android: builder de Room con `Context`, engine OkHttp |
| `src/iosMain` | Solo iOS: builder de Room en Documents, engine Darwin, `initKoin()` |
| `src/commonTest` | Tests unitarios con fakes |
| `schemas/` | Esquema de la base de datos que exporta Room (se versiona en git) |

`expect` / `actual`: en `commonMain` se declara **qué** hace falta (`expect val
platformModule`) y cada plataforma aporta **cómo** (`actual val platformModule`).

Tests: `./gradlew :sharedLogic:testAndroidHostTest`
