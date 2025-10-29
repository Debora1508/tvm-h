// build.gradle.kts (Project-level)

plugins {
    // Esses plugins são aplicados apenas no módulo :app
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    id("androidx.navigation.safeargs.kotlin") apply false
}
