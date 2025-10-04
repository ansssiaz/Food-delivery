@file:Suppress("UnstableApiUsage")

include(":component:ui-components")
include(":shared:feature:welcome-screen")
include(":shared:feature:sign-up-screen")
include(":shared:core")
include(":component:theme")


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
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Food Delivery"
include(":app")
 