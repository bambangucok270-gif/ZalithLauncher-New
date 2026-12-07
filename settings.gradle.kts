
pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io")
    }
}

rootProject.name = "Zalith Launcher New"

include(":ZalithLauncherNew")
include(":jre_lwjgl3glfw")

// Verify module directories
project(":ZalithLauncherNew").projectDir =
    file("ZalithLauncherNew")

project(":jre_lwjgl3glfw").projectDir =
    file("jre_lwjgl3glfw")
