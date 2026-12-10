package com.iesvb.psp.ut3.b6

import java.io.OutputStreamWriter
import java.io.PrintWriter
import java.net.ConnectException
import java.net.InetAddress
import java.net.Socket
import kotlin.concurrent.thread
import kotlin.text.Charsets.UTF_8

// ClienteChat.kt · Cliente del chat (puerto 5001). Ya viene hecho. Un hilo escribe en pantalla
// lo que llega del servidor y el principal envía lo que tecleas. Termina con /salir.
fun main() {
    try {
        Socket(InetAddress.getLoopbackAddress(), 5001).use { socket ->
            val entrada = socket.getInputStream().bufferedReader()
            val salida = PrintWriter(OutputStreamWriter(socket.getOutputStream(), UTF_8), true)
            val lector = thread(name = "lector") {
                while (true) {
                    val linea = entrada.readLine() ?: break
                    println("< $linea")
                }
            }
            while (true) {
                val texto = readlnOrNull() ?: break
                salida.println(texto)
                if (texto.trim() == "/salir") break
            }
            socket.shutdownOutput()          // avisa al servidor de que no enviamos más
            lector.join(2000)                // y espera su despedida
        }
    } catch (e: ConnectException) {
        println("No he podido conectar con el chat: ${e.message}")
    }
}
