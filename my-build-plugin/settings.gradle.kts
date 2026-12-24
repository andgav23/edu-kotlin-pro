
apply(from = "../gradle/repos.gradle.kts")
val repoUrl = extra["mavenRepoUrl"] as String

dependencyResolutionManagement {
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
}
