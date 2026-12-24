package ru.otus.plugin

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.jvm.toolchain.JavaLanguageVersion
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.repositories
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension

@Suppress("unused")
internal class BuildPluginJvm : Plugin<Project> {

    override fun apply(project: Project) = with(project) {
        pluginManager.apply("org.jetbrains.kotlin.jvm")
        group = rootProject.group
        version = rootProject.version

        // Единый Java toolchain для всех JVM-модулей — версия берётся из version catalog,
        // поэтому не зависит от переменных окружения (JAVA_HOME) и от JVM демона Gradle.
        val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")
        val jvmLanguage = libs.findVersion("jvmLanguage").get().requiredVersion
        val jvmCompiler = libs.findVersion("jvmCompiler").get().requiredVersion

        val kotlinExtension = extensions.getByType<KotlinJvmProjectExtension>()
        kotlinExtension.jvmToolchain {
            languageVersion.set(JavaLanguageVersion.of(jvmLanguage.toInt()))
        }
        kotlinExtension.compilerOptions.jvmTarget.set(JvmTarget.valueOf("JVM_$jvmCompiler"))

        val repoUrl = ReposUrlResolver.resolve(project)
        repositories {
            maven { setUrl(repoUrl) }
        }
    }
}