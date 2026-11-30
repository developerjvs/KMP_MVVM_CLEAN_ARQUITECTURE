# commonTest

Tests unitarios. Cada test está en el **mismo paquete** que la clase que prueba y se
llama `<Clase>Test` (uno por clase).

| Carpeta | Contenido |
|---|---|
| `fake/` | Dobles de test escritos a mano, compartidos por todos los tests |
| `testutil/` | Utilidades: datos de prueba, `MockEngine` de Ktor, dispatcher de prueba |
| `data/`, `domain/`, `ui/` | Tests de mappers, API, repositorios, casos de uso y ViewModels |

Se usan **fakes**, no librerías de mocks: son implementaciones reales y sencillas de
las interfaces, fáciles de leer y de reutilizar.

Los nombres de los tests usan guiones bajos (`devuelve_el_personaje`) en lugar de
espacios entre comillas invertidas, porque Kotlin/Native (iOS) no admite espacios.

Ejecutar: `./gradlew :sharedLogic:testAndroidHostTest`
