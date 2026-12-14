apply(from = "gradle/repos.gradle.kts")
val repoUrl = extra["mavenRepoUrl"] as String

dependencyResolutionManagement {
    // Use the repository selected from local.properties in all subprojects.
    @Suppress("UnstableApiUsage")
    repositories {
        maven(url = repoUrl)
    }
}

pluginManagement {
    repositories {
        // pluginManagement выполняется раньше apply(from=...), поэтому читаем local.properties напрямую
        val props = java.util.Properties().apply {
            val f = java.io.File("local.properties")
            if (f.isFile) load(f.inputStream())
        }
        maven(url = props.getProperty("plugin.repos.url") ?: "https://plugins.gradle.org/m2")
    }
}

plugins {
    // Use the Foojay Toolchains plugin to automatically download JDKs required by subprojects.
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

includeBuild("lessons")
includeBuild("my-build-plugin")
includeBuild("mybag")

rootProject.name = "edu-kotlin-pro"
