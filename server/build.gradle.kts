
plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(ktorLibs.plugins.ktor)
    alias(libs.plugins.kotlin.serialization)
    application
}

group = "io.adik5050.discord_like"
version = "1.0.0"

application {
    mainClass.set("io.adik5050.discord_like.server.ApplicationKt")
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    implementation(ktorLibs.ktor.server.core)
    implementation(ktorLibs.ktor.server.netty)
    implementation(ktorLibs.ktor.server.content.negotiation)
    implementation(ktorLibs.ktor.serialization.kotlinx.json)
    implementation(ktorLibs.logback.classic)

    testImplementation(ktorLibs.ktor.server.test.host)
    testImplementation(libs.kotlin.testJunit)
}