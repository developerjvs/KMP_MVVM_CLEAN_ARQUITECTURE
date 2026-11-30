# Rick and Morty · Plantilla KMP

Plantilla **didáctica** de Kotlin Multiplatform con Clean Architecture. Muestra los
personajes de la [API de Rick and Morty](https://rickandmortyapi.com/), su detalle y
permite guardar favoritos con el corazón (también se ven sin conexión).

Cada carpeta tiene un `README.md` que explica su papel, y cada archivo un comentario
KDoc al principio.

## Tecnologías

| Para qué | Librería |
|---|---|
| Código compartido Android / iOS | Kotlin Multiplatform |
| Inyección de dependencias | Koin (DSL) |
| Red | Ktor + kotlinx.serialization |
| Base de datos | Room 3 (`androidx.room3`) con SQLite incluido |
| Interfaz Android | Jetpack Compose + Material 3 |
| Navegación | Navigation Compose con rutas tipadas |
| Imágenes | Coil 3 |
| Asincronía | Corrutinas y `Flow` |

## Módulos

| Módulo | Contenido |
|---|---|
| [`sharedLogic`](sharedLogic) | Compartido: `data`, `domain`, `di` y los ViewModels de `ui` |
| [`androidApp`](androidApp) | Android: pantallas Compose, navegación, tema y arranque de Koin |
| [`iosApp`](iosApp) | iOS: proyecto Xcode con SwiftUI (la interfaz es una fase futura) |
| [`sharedUI`](sharedUI) | Sin uso: solo serviría con interfaz compartida (ver su README) |

## Arquitectura

```
androidApp / iosApp          sharedLogic
┌───────────────┐   ┌──────────────────────────────────────────────────────┐
│  Pantallas    │──▶│ ui (ViewModels) ──▶ domain (casos de uso) ◀── data   │
│ Compose/Swift │   │                     modelos, interfaces    Ktor, Room│
└───────────────┘   └──────────────────────────────────────────────────────┘
```

- **domain** es Kotlin puro y no depende de nadie.
- **data** implementa los repositorios de `domain` (`CharacterRepositoryImpl`…).
- **ui** usa solo casos de uso y expone un `StateFlow<UiState>` por pantalla.
- **di** une cada interfaz con su implementación (`…Impl`) con Koin.
- Los errores viajan como `AppResult` / `AppError`; las excepciones no salen de `data`.

## Ejecutar

- App Android: `./gradlew :androidApp:installDebug` (o Run en Android Studio).
- Tests: `./gradlew :sharedLogic:testAndroidHostTest`.
- iOS: abrir `iosApp` en Xcode (necesita un Mac).
