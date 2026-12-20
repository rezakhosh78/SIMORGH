pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        maven {
            name = "BundledProfileInstaller"
            url = uri(rootDir.resolve("vendor/maven"))
            content { includeVersion("androidx.profileinstaller", "profileinstaller", "1.3.1") }
        }
        google()
        mavenCentral()
        flatDir { dirs("libs") }
    }
}

rootProject.name = "SIMORGH-App"
