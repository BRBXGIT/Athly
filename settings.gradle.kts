pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Athly"
include(":app")
include("core")
include("feature")
include(":core:design-system")
include(":core:local")
include(":core:location")
include(":core:domain")
include(":core:data")
include(":feature:settings")
include(":feature:track")
include(":feature:onboarding")
include(":core:common")
