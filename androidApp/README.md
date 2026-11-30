# androidApp

La **aplicación Android**. Contiene solo lo que es propio de Android:

- La interfaz con **Jetpack Compose** (`ui/`).
- El arranque de Koin (`PracticeApplication`) y la única Activity (`MainActivity`).
- Textos e iconos en `src/main/res/`.

Todo lo demás (datos, dominio, ViewModels) viene de `:sharedLogic`, que también
usará la app de iOS.

```
androidApp (pantallas Compose) ──▶ sharedLogic (ViewModels → casos de uso → repositorios)
```

Ejecutar: `./gradlew :androidApp:installDebug` o el botón Run de Android Studio.
