package com.iesvb.psp.ut3

import java.io.BufferedReader
import java.io.OutputStreamWriter
import java.io.PrintWriter
import java.net.InetAddress
import java.net.Socket
import kotlin.concurrent.thread
import kotlin.text.Charsets.UTF_8

// Ayudas.kt · Un cliente mínimo para las pruebas: lee y escribe líneas, con límite de espera
class ClientePrueba(puerto: Int, esperaMs: Int = 3000) : AutoCloseable {
    val socket = Socket(InetAddress.getLoopbackAddress(), puerto)
    val entrada: BufferedReader
    val salida: PrintWriter

    init {
        socket.soTimeout = esperaMs        // así una prueba nunca se queda colgada
        entrada = socket.getInputStream().bufferedReader()
        salida = PrintWriter(OutputStreamWriter(socket.getOutputStream(), UTF_8), true)
    }

    // Envía una línea y devuelve la respuesta
    fun pedir(linea: String): String? {
        salida.println(linea)
        return entrada.readLine()
    }

    override fun close() = socket.close()
}

// Arranca un servidor en un hilo (servir() bloquea) y devuelve ese hilo
fun arrancar(servir: () -> Unit): Thread = thread(name = "servidor-prueba", isDaemon = true) {
    servir()
}
