# sharedUI

Módulo para **interfaz compartida** entre plataformas con Compose Multiplatform.

## Solo se usa si hay UI compartida

En esta plantilla cada plataforma tiene su propia interfaz, así que este módulo
**no se usa**:

| Plataforma | Dónde está su interfaz | Tecnología |
|---|---|---|
| Android | `androidApp` | Jetpack Compose |
| iOS | `iosApp` | SwiftUI |

Lo que sí comparten ambas (`data`, `domain` y los ViewModels) está en `sharedLogic`.

El código que contiene es el de ejemplo del Wizard y se conserva como punto de partida.

## Cuándo usarlo

Cuando quieras escribir una pantalla una sola vez y mostrarla en varias plataformas
(por ejemplo, Compose también en iOS, o una versión de escritorio).

## Cómo activarlo

1. Añade en `sharedUI/build.gradle.kts` los targets que vayan a usarlo. Hoy solo tiene Android.
2. Declara `implementation(project(":sharedUI"))` en el módulo de la aplicación.
3. Escribe las pantallas compartidas en `src/commonMain`.
