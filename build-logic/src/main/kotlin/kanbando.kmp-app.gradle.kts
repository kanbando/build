/**
 * Convention plugin for Kotlin Multiplatform application modules (e.g. `composeApp`).
 *
 * Like kmp-library but uses com.android.application and adds Compose Multiplatform.
 * Does NOT declare dependencies — each module declares its own via the version catalog.
 */
plugins {
    id("org.jetbrains.kotlin.multiplatform")
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.serialization")
    id("org.jetbrains.compose")
    id("org.jetbrains.kotlin.plugin.compose")
    id("app.cash.sqldelight")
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

    // Desktop (JVM)
    jvm("desktop")

    // Web (Wasm — experimental)
    @OptIn(org.jetbrains.kotlin.gradle.ExperimentalWasmDsl::class)
    wasmJs {
        browser {
            testTask {
                useKarma {
                    // ChromeHeadlessNoSandbox is required for Docker/CI environments
                    // where Chrome runs as root (no user namespace sandbox available).
                    // CHROME_BIN env var can point to Chromium on platforms where
                    // Google Chrome is unavailable (e.g. ARM64 Linux → chromium).
                    useChromeHeadlessNoSandbox()
                }
            }
        }
        binaries.executable()
    }
}

android {
    compileSdk = 35
    defaultConfig {
        minSdk = 26
        targetSdk = 35
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
    buildFeatures {
        compose = true
    }
}
