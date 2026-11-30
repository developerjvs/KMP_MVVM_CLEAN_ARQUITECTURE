# iosApp

Proyecto **Xcode** de la app iOS (no es un módulo Gradle). Usará **SwiftUI** y el
framework `SharedLogic` (data, domain y ViewModels compartidos).

Estado: la interfaz SwiftUI es una fase futura. Hoy muestra una pantalla provisional.

Pasos previstos:

1. Llamar a `KoinIosKt.doInitKoin()` al arrancar (`iOSApp.swift`).
2. Observar los `StateFlow` de los ViewModels desde Swift (necesita un puente, por
   ejemplo SKIE o KMP-NativeCoroutines).
3. Escribir las pantallas de lista, detalle y favoritos en SwiftUI.

Se abre y ejecuta desde Xcode, en un Mac.
