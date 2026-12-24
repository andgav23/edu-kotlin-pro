plugins {
    id("my-build-jvm")
    id("maven-publish")
}

// упаковываем спецификацию и добавляем доступ в рантайме для всех модулей проекта как единый источник истины
val specsZip = tasks.register<Zip>("specsZip") {
    description = "Упаковка спецификаций в Zip-архив"
    archiveClassifier.set("spec")
    archiveExtension.set("zip")
    from("specs")
}

configurations {
    runtimeElements {
        outgoing.artifact(specsZip)
    }
}