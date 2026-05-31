plugins {
    // Kotlin
    alias(libs.plugins.kotlin.android)
    // Compose compiler
    alias(libs.plugins.compose.compiler)
    // Android
    alias(libs.plugins.android.library)
    // Serialization
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.example.home"
    compileSdk = 36

    defaultConfig { minSdk = 29 }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures { compose = true }

    kotlin {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
            freeCompilerArgs.add("-Xcontext-parameters")
        }
    }
}

dependencies {

    // --- Modules ---
    // Core
    implementation(project(":core:common"))
    implementation(project(":core:design-system"))
    implementation(project(":core:domain"))

    // --- Libraries ---
    // Map libre
    implementation(libs.maplibre.compose.material3)
    // Navigation
    implementation(libs.navigation.compose)
    // Material 3
    implementation(libs.androidx.material3.android)
    // Compose bom
    implementation(platform(libs.androidx.compose.bom))
    // Compose runtime
    implementation(libs.androidx.compose.runtime)
    // Compose preview
    implementation(libs.androidx.ui.tooling.preview)
    debugImplementation(libs.androidx.ui.tooling)
    // Compose immutable list
    implementation(libs.kotlinx.collections.immutable)
    // Google play location services
    implementation(libs.play.services.location)
    // Koin
    implementation(libs.koin.androidx.compose)
    implementation(libs.koin.core)
}