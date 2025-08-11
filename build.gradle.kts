plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.application)
}

group = "com.dota2"
version = "0.1.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation(libs.kotlin.stdlib)

    //ktor
    implementation(libs.ktor.server.core)
    implementation(libs.ktor.server.netty)
    implementation(libs.ktor.server.content.negotiation)
    implementation(libs.ktor.serialization.jackson)
    implementation(libs.ktor.server.call.logging)
    implementation(libs.ktor.server.status.pages)
    implementation(libs.ktor.server.cors)
    implementation(libs.ktor.server.compression)
    implementation(libs.ktor.server.resources)
    implementation(libs.ktor.server.swagger)

    //koin
    implementation(libs.koin.core)
    implementation(libs.koin.ktor)

    //typesafe
    implementation(libs.typesafe.config)

    //exposed
    implementation(libs.exposed.core)
    implementation(libs.exposed.dao)
    implementation(libs.exposed.jdbc)
    implementation(libs.exposed.kotlin.datetime)

    //hikari
    implementation(libs.hikari)

    //postgres
    implementation(libs.postgres)

    //dataType
    implementation(libs.jackson.datatype.jsr310)
}

application {
    mainClass.set("com.dota2.ApplicationKt")
}

kotlin {
    jvmToolchain(17)
}
