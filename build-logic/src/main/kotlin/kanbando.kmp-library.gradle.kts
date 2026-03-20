/**
 * Convention plugin for Kotlin Multiplatform library modules (e.g. `core`).
 *
 * Configures: Kotlin targets, Android library settings, compiler options.
 * Does NOT declare dependencies — each module declares its own via the version catalog.
 */
plugins {
    id("org.jetbrains.kotlin.multiplatform")
    id("com.android.library")
    id("org.jetbrains.kotlin.plugin.serialization")
}

kotlin {
    androidTarget {
        compilations.all {
            kotlinOptions { jvmTarget = "21" }
        }
    }

    // iOS
    iosX64()
    iosArm64()
    iosSimulatorArm64()

    // JVM (server + desktop)
    jvm()

    // Web
    js(IR) { browser() }
    wasmJs { browser() }
}

android {
    compileSdk = 35
    defaultConfig { minSdk = 26 }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}
