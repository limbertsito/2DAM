package com.iesvb.psp.ut3

// Log.kt · Escribe cada mensaje con el nombre del hilo que lo produce (apartados 8 y 10)
fun log(mensaje: String) {
    val hilo = Thread.currentThread()
    // Los hilos virtuales no tienen nombre: usamos su número
    val nombre = if (hilo.name.isEmpty()) "virtual-${hilo.threadId()}" else hilo.name
    println("[$nombre] $mensaje")
}
