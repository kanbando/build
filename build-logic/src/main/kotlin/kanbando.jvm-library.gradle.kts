/**
 * Convention plugin for JVM-only library/application modules (e.g. `server`).
 *
 * Configures: Kotlin JVM toolchain, serialization.
 * Does NOT declare dependencies — each module declares its own via the version catalog.
 */
plugins {
    id("org.jetbrains.kotlin.jvm")
    id("org.jetbrains.kotlin.plugin.serialization")
}

kotlin {
    jvmToolchain(21)
}
