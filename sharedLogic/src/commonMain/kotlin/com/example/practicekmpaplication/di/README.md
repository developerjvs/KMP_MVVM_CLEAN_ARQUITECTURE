# di

Inyección de dependencias con **Koin** (DSL). Aquí se declara cómo se crea cada
pieza y quién la recibe. Las clases no crean sus dependencias: las reciben por
constructor, y Koin las conecta.

| Archivo | Qué registra |
|---|---|
| `AppModules.kt` | La lista con todos los módulos, para `startKoin` |
| `PlatformModule.kt` | `expect`: engine HTTP y builder de Room, distintos por plataforma |
| `NetworkModule.kt` | `HttpClient` y `CharacterApi` |
| `DatabaseModule.kt` | `AppDatabase` y su DAO |
| `DataModule.kt` | Dispatcher de E/S, data sources y repositorios (interfaz → `Impl`) |
| `DomainModule.kt` | Casos de uso |
| `UiModule.kt` | ViewModels |
| `IoDispatcher.kt` | Nombre (qualifier) del dispatcher de E/S |

Vocabulario de Koin:

| DSL | Significado |
|---|---|
| `single { }` | Una sola instancia para toda la app |
| `factory { }` | Una instancia nueva cada vez que se pide |
| `viewModel { }` | Un ViewModel ligado al ciclo de vida de la pantalla |
| `singleOf(::Clase)` | Igual que `single`, resolviendo el constructor automáticamente |
| `bind<Interfaz>()` | Registra la implementación bajo el tipo de su interfaz |
| `get()` | Pide a Koin una dependencia ya registrada |

Dónde arranca Koin: `PracticeApplication` (Android) e `initKoin()` en `iosMain` (iOS).
