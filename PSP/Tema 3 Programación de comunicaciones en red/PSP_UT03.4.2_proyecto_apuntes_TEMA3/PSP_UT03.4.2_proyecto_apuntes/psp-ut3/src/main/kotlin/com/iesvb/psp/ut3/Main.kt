package com.iesvb.psp.ut3

// Main.kt · Comprueba que el proyecto funciona y muestra el entorno
fun main() {
    println("Proyecto psp-ut3 listo")
    println("Java ${System.getProperty("java.version")} · Kotlin ${KotlinVersion.CURRENT}")
    println("Equipo local: ${java.net.InetAddress.getLoopbackAddress()}")
}
