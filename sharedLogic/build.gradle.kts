import org.jetbrains.kotlin.gradle.dsl.JvmTarget

// sharedLogic: código compartido entre Android e iOS (data, domain, di y los ViewModels de ui).
// No usa Compose: cada plataforma dibuja su propia interfaz.
plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.kotlinSerialization) // DTOs con @Serializable
    alias(libs.plugins.ksp)                 // genera el código de Room
    alias(libs.plugins.room)                // exporta el esquema de la base de datos
}

kotlin {
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "SharedLogic"
            isStatic = true
        }
    }
    android {
       namespace = "com.example.practicekmpaplication.sharedLogic"
       compileSdk = libs.versions.android.compileSdk.get().toInt()
       minSdk = libs.versions.android.minSdk.get().toInt()
       compilerOptions {
           jvmTarget = JvmTarget.JVM_11
       }
       androidResources {
           enable = true
       }
       withHostTest {
           isIncludeAndroidResources = true
       }
    }
    compilerOptions {
        // Room necesita un `expect object` (AppDatabaseConstructor); esto silencia el aviso Beta.
        freeCompilerArgs.add("-Xexpect-actual-classes")
    }
    sourceSets {
        commonMain.dependencies {
            implementation(libs.kotlinx.coroutines.core)
            implementation(libs.kotlinx.serialization.json)
            // Red
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.contentNegotiation)
            implementation(libs.ktor.client.logging)
            implementation(libs.ktor.serialization.kotlinxJson)
            // Base de datos
            implementation(libs.room.runtime)
            implementation(libs.sqlite.bundled)
            // Inyección de dependencias
            api(libs.koin.core)
            implementation(libs.koin.coreViewmodel)
            // ViewModel multiplataforma (lo reutilizarán Android y, más adelante, SwiftUI)
            api(libs.androidx.lifecycle.viewmodel)
        }
        androidMain.dependencies {
            implementation(libs.ktor.client.okhttp)
            implementation(libs.koin.android)
        }
        iosMain.dependencies {
            implementation(libs.ktor.client.darwin)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
            implementation(libs.kotlinx.coroutines.test)
            implementation(libs.ktor.client.mock)
        }
    }
}

// Room genera su código con KSP para cada plataforma.
dependencies {
    add("kspAndroid", libs.room.compiler)
    add("kspIosArm64", libs.room.compiler)
    add("kspIosSimulatorArm64", libs.room.compiler)
}

room3 {
    schemaDirectory("$projectDir/schemas")
}
