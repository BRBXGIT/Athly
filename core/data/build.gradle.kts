plugins {
    // Android
    alias(libs.plugins.android.library)
    // Kotlin
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.data"
    compileSdk = 36

    defaultConfig { minSdk = 29 }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlin {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }
}

dependencies {

    // --- Modules ---
    // Core
    implementation(project(":core:local"))
    implementation(project(":core:track"))
    implementation(project(":core:domain"))

    // --- Libraries ---
    // Koin
    implementation(libs.koin.core)
    implementation(libs.koin.android)
    // Moshi
    implementation(libs.moshi)
    implementation(libs.moshi.kotlin)
}