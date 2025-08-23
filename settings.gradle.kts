pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
        maven {
            url = uri("https://jitpack.io")
        }

    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven {
            url = uri("https://jitpack.io")
        }

    }
}

rootProject.name = "FootballPlayer"
include(":app")
include(":domain")
include(":data")
include(":features:player_list")
include(":core")
include(":domain:baseModel")
include(":features:followed_players")
include(":features:common")
