pluginManagement {                                        // BLOCK: where Gradle downloads build PLUGINS from
    repositories {                                        // List of online stores
        google()                                          // Google's Maven (Android plugins)
        mavenCentral()                                    // Main public library store
        gradlePluginPortal()                              // Gradle's own plugin store
    }
}

dependencyResolutionManagement {                          // BLOCK: where Gradle downloads app LIBRARIES from
    // Error if a module tries to add its own stores (keeps it central)
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {                                        // The allowed stores
        google()                                          // Google's Maven (androidx libraries)
        mavenCentral()                                    // Main public library store (Coil, JUnit)
    }
}

rootProject.name = "MathDuel"                             // Name of the whole project
include(":app")                                           // Tell Gradle the project has one module called "app"
