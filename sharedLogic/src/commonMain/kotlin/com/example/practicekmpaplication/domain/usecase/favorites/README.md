# domain/usecase/favorites

Casos de uso de los **favoritos**. Los usan la pestaña Favoritos, la lista y el detalle.

| Archivo | Qué hace |
|---|---|
| `GetFavoritesStreamUseCase.kt` | Observa la lista de favoritos (`Flow`) |
| `GetFavoriteIdsStreamUseCase.kt` | Observa solo los ids, para pintar el corazón lleno o vacío |
| `ToggleFavoriteUseCase.kt` | Añade o quita un favorito al pulsar el corazón |
