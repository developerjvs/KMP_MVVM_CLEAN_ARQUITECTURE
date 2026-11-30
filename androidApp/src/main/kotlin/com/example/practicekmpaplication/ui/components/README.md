# ui/components

Composables **reutilizables**. No tienen ViewModel: reciben datos y avisan con lambdas.

| Archivo | Qué dibuja |
|---|---|
| `CharacterCard.kt` | Fila de personaje: foto, nombre, estado y corazón |
| `CharacterImage.kt` | Imagen remota con Coil y fondo de reserva |
| `FavoriteButton.kt` | El corazón lleno / vacío |
| `StatusIndicator.kt` | Punto de color + "Vivo - Human" |
| `LoadingView.kt` | Indicador de carga centrado |
| `MessageView.kt` | Mensaje a pantalla completa (error o vacío) con "Reintentar" opcional |
| `FavoriteErrorSnackbarEffect.kt` | Muestra el error de favoritos en un Snackbar y lo marca como consumido |
