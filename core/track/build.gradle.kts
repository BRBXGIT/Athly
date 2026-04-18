plugins {
    // Android
    alias(libs.plugins.android.library)
    // Kotlin
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.location"
    compileSdk = 36

    defaultConfig { minSdk = 29 }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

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
    implementation(project(":core:design-system"))
    implementation(project(":core:common"))

    // --- Libraries ---
    implementation(libs.kotlinx.coroutines.core)
    // Google play location services
    implementation(libs.play.services.location)
    // Koin
    implementation(libs.koin.core)
    implementation(libs.koin.android)
}