# ui/common

Utilidades de interfaz compartidas por varias pantallas.

| Archivo | Qué hace |
|---|---|
| `AppErrorMessage.kt` | `AppError.toMessage()`: texto de `strings.xml` para cada error |
| `CharacterStatusLabel.kt` | `CharacterStatus.toLabel()` y `toColor()` |

Los ViewModels (compartidos con iOS) no conocen textos: dicen **qué** pasó, y aquí se
decide **cómo** contarlo en Android.
