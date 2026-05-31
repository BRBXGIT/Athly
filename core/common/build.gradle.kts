plugins {
    // Android
    alias(libs.plugins.android.library)
    // Kotlin
    alias(libs.plugins.kotlin.android)
    // Compose compiler
    alias(libs.plugins.compose.compiler)
}

android {
    namespace = "com.example.common"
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

    buildFeatures { compose = true }
}

dependencies {

    // --- Libraries ---
    // Viewmodel lifecycle
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    // Nav
    implementation(libs.navigation.compose)
    // Compose bom
    implementation(platform(libs.androidx.compose.bom))
    // Compose runtime
    implementation(libs.androidx.compose.runtime)
    debugImplementation(libs.androidx.ui.tooling)
    // Material 3
    implementation(libs.androidx.material3.android)
    // Koin
    implementation(libs.koin.core)
    implementation(libs.koin.android)
    // Moshi
    implementation(libs.moshi)
    implementation(libs.moshi.kotlin)
}