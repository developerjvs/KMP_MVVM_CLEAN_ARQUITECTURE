# com.example.practicekmpaplication (sharedLogic)

Paquete raíz del código compartido, organizado **por capas**:

| Carpeta | Capa |
|---|---|
| `domain/` | Negocio: modelos, interfaces de repositorio y casos de uso. Kotlin puro |
| `data/` | Datos: API (Ktor), base de datos (Room), mappers e implementaciones |
| `ui/` | ViewModels y `UiState`, reutilizables por Android e iOS |
| `di/` | Módulos de Koin que conectan todo |

Dónde va una clase: si conoce Ktor, Room, SQL o JSON → `data`; si es Kotlin puro que
describe el negocio → `domain`; si gestiona el estado de una pantalla → `ui`.
