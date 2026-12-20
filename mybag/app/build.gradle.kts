
plugins {
    id("my-build-jvm")
    application
}

application {
    mainClass.set("ru.otus.app.MybagAppKt")
}

dependencies {
    implementation(kotlin("test"))
    implementation(libs.kotlinxDatetime)
}
