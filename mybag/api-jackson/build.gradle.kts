plugins {
    id("my-build-jvm")
    alias(libs.plugins.openapi.generator)
}

// 1. Настраиваем конфигурацию для получения файла из другого проекта
val specsFromLib by configurations.creating {
    isCanBeResolved = true
    isCanBeConsumed = false
}

dependencies {
    // Используем созданную ранее конфигурацию "specsFromLib" локального openapi-модуля со спецификациями.
    specsFromLib(project(":openapi"))

    implementation(kotlin("stdlib"))
    // api, а не implementation: публичный API модуля (val apiV1Mapper: JsonMapper)
    // использует типы Jackson 3, поэтому они должны быть видны потребителям
    api(libs.jackson.kotlin)
    testImplementation(kotlin("test-junit"))
}

val specDir = layout.buildDirectory.dir("specs")

tasks {
    // 2. Распаковка архива
    val extractLibSpecs by registering(Copy::class) {
        description = "Извлекаем содержимое архива во временную директорию"
        dependsOn(specsFromLib)
        // Распаковываем ZIP-файл, извлекая только спецификации (*.yaml).
        // FileTree строится на этапе конфигурации (совместимо с configuration cache).
        from(specsFromLib.files.map { project.zipTree(it) }) {
            include("**/*.yaml")
        }
        duplicatesStrategy = DuplicatesStrategy.EXCLUDE
        into(specDir)
    }

    // 3. Привязываем генерацию к распаковке
    val openApiGenerate by getting() {
        dependsOn(extractLibSpecs)
    }

    compileKotlin {
        dependsOn(openApiGenerate)
    }
}

openApiGenerate {
    val openapiGroup = "${rootProject.group}.mybag.api.v1"
    generatorName.set("kotlin")
    packageName.set(openapiGroup)
    apiPackage.set("$openapiGroup.api")
    modelPackage.set("$openapiGroup.models")
    invokerPackage.set("$openapiGroup.invoker")

    // 4. Указываем конкретный файл внутри распакованной папки
    inputSpec.set(specDir.map { it.file("my-bag-openapi.yaml").asFile.absolutePath })

    globalProperties.apply {
        put("models", "")
        put("modelDocs", "false")
    }

    configOptions.set(
        mapOf(
            "dateLibrary" to "string",
            "enumPropertyNaming" to "UPPERCASE",
            "serializationLibrary" to "jackson",
            "collectionType" to "list"
        )
    )
}

sourceSets {
    main {
        // Путь генерации по умолчанию для плагина (обычно build/generate-resources/main/...)
        java.srcDir(layout.buildDirectory.dir("generate-resources/main/src/main/kotlin"))
    }
}
