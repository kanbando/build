plugins {
    `kotlin-dsl`
}

dependencies {
    // Expose the version catalog to precompiled script plugins (standard workaround)
    implementation(files(libs.javaClass.superclass.protectionDomain.codeSource.location))

    // These artifacts must be on the classpath so convention plugins can apply them
    implementation(libs.kotlin.gradlePlugin)
    implementation(libs.android.gradlePlugin)
    implementation(libs.compose.multiplatform.gradlePlugin)
    implementation(libs.kotlin.compose.gradlePlugin)
    implementation(libs.kotlin.serialization.gradlePlugin)
    implementation(libs.sqldelight.gradlePlugin)
}
