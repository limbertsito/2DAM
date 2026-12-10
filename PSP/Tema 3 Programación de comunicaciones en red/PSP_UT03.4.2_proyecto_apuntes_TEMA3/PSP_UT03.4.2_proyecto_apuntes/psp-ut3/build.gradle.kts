// build.gradle.kts · Construcción del proyecto: Kotlin/JVM con JDK 21
plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

repositories {
    mavenCentral()
}

dependencies {
    // Sin librerías externas: los sockets (java.net) y los hilos vienen con la JVM
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

// Programa que lanza «./gradlew run»; se elige con -Pprograma=paquete.ClaseKt
application {
    mainClass = providers.gradleProperty("programa").orElse("com.iesvb.psp.ut3.MainKt")
}

// Para que los clientes puedan leer del teclado (o de una tubería) con «./gradlew run»
tasks.named<JavaExec>("run") {
    standardInput = System.`in`
}

tasks.test {
    useJUnitPlatform()
}
