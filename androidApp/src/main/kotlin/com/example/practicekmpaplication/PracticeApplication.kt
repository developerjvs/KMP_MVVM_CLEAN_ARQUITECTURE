package com.example.practicekmpaplication

import android.app.Application
import com.example.practicekmpaplication.di.appModules
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

/**
 * Clase `Application` de Android: lo primero que se ejecuta al abrir la app.
 *
 * Arranca Koin con los módulos de `sharedLogic`. Se registra en el
 * `AndroidManifest.xml` con `android:name=".PracticeApplication"`.
 */
class PracticeApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()              // muestra en Logcat qué crea Koin
            androidContext(this@PracticeApplication) // Context para Room (PlatformModule)
            modules(appModules)
        }
    }
}
