apply(from = "../gradle/repos.gradle.kts")
val repoUrl = extra["mavenRepoUrl"] as String

dependencyResolutionManagement {
    // Use the repository selected from local.properties in all subprojects.
    @Suppress("UnstableApiUsage")
    repositories {
        maven(url = repoUrl)
    }
    versionCatalogs {
        create("libs") {
            from(files("../gradle/libs.versions.toml"))
        }
    }
}

pluginManagement {
    repositories {
        val props = java.util.Properties().apply {
            val f = java.io.File("../local.properties")
            if (f.isFile) load(f.inputStream())
        }
        maven(url = props.getProperty("plugin.repos.url") ?: "https://plugins.gradle.org/m2")
    }
    includeBuild("../my-build-plugin")
}

plugins {
    // Use the Foojay Toolchains plugin to automatically download JDKs required by subprojects.
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

include(":example-kmp")
include(":app")
include(":openapi")
include(":api-jackson")
include(":common")
include(":mappers")

rootProject.name = "mybag"
