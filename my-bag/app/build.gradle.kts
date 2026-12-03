
plugins {
    id("my-build-jvm")
    application
}

application {
    mainClass.set("ru.otus.app.MyBagAppKt")
}

dependencies {
    implementation(kotlin("test"))
    implementation(libs.kotlinxDatetime)
}
