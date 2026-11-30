# ui/characterdetail

Estado y lógica de la pantalla **Detalle de personaje**.

| Archivo | Qué es |
|---|---|
| `CharacterDetailUiState.kt` | Estado: carga, personaje, si es favorito y errores |
| `CharacterDetailViewModel.kt` | Carga el personaje (con respaldo offline) y gestiona el corazón. Recibe el id como parámetro de Koin |

La pantalla Android está en `androidApp/…/ui/characterdetail/CharacterDetailScreen.kt`.
