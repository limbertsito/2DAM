package com.iesvb.psp.ut3.depurar

import java.io.BufferedWriter
import java.io.OutputStreamWriter
import java.net.InetAddress
import java.net.ServerSocket
import java.net.Socket
import java.net.SocketTimeoutException
import kotlin.concurrent.thread
import kotlin.text.Charsets.UTF_8

// SinFlush.kt · Olvidar el flush: la línea se queda en el buffer y el servidor no la recibe
// (apartado 10.3)
fun main() {
    val servidor = ServerSocket(0, 50, InetAddress.getLoopbackAddress())
    thread(name = "servidor", isDaemon = true) {
        servidor.accept().use { cliente ->
            val linea = cliente.getInputStream().bufferedReader().readLine()
            cliente.getOutputStream().write("OK recibido: $linea\n".toByteArray(UTF_8))
        }
    }

    Socket(InetAddress.getLoopbackAddress(), servidor.localPort).use { socket ->
        // para no esperar eternamente
        socket.soTimeout = 2000
        val salida = BufferedWriter(OutputStreamWriter(socket.getOutputStream(), UTF_8))
        val entrada = socket.getInputStream().bufferedReader()

        // escrito... pero solo en el buffer
        salida.write("PRODUCTOS\n")
        println("Línea escrita, sin flush. Esperando respuesta 2 segundos...")
        try {
            println("Respuesta: ${entrada.readLine()}")
        } catch (e: SocketTimeoutException) {
            println("Sin respuesta: ${e.message}. La línea no ha salido todavía.")
        }

        // ahora sí sale por la red
        salida.flush()
        println("Con flush, respuesta: ${entrada.readLine()}")
    }
    servidor.close()
}
