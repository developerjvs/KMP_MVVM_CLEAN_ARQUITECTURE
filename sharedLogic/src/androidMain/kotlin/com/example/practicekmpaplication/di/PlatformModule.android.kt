package com.example.practicekmpaplication.di

import com.example.practicekmpaplication.data.local.getDatabaseBuilder
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

/**
 * Android: motor HTTP OkHttp y builder de Room con el `Context` de la app.
 * `androidContext()` es el `Context` que se pasa en `startKoin` (`PracticeApplication`).
 */
actual val platformModule = module {
    single<HttpClientEngine> { OkHttp.create() }
    single { getDatabaseBuilder(androidContext()) }
}
