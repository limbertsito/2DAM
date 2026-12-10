package com.iesvb.psp.ut3.eco

import com.iesvb.psp.ut3.log
import java.io.IOException
import java.io.OutputStreamWriter
import java.io.PrintWriter
import java.net.InetAddress
import java.net.ServerSocket
import java.net.Socket
import java.net.SocketException
import kotlin.text.Charsets.UTF_8

// ServidorEco.kt · Servidor TCP que devuelve cada línea que recibe, un cliente cada vez
// (apartado 6)
class ServidorEco(puerto: Int = 5000) {
    // [trozo:abrir]
    // Solo escucha en 127.0.0.1: nadie de fuera del equipo puede conectarse
    private val servidor = ServerSocket(puerto, 50, InetAddress.getLoopbackAddress())
    // [/trozo]

    // Puerto real (si se pide el 0, el sistema elige uno libre)
    val puerto: Int get() = servidor.localPort

    // [trozo:servir]
    fun servir() {
        log("Servidor de eco escuchando en 127.0.0.1:$puerto")
        while (!servidor.isClosed) {
            try {
                // espera aquí hasta que alguien se conecte
                val cliente = servidor.accept()
                atender(cliente)
            } catch (e: SocketException) {
                if (!servidor.isClosed) throw e      // si lo hemos cerrado nosotros, es normal
            }
        }
    }
    // [/trozo]

    // [trozo:atender]
    private fun atender(cliente: Socket) {
        try {
            // use cierra el socket al terminar el bloque
            cliente.use {
                log("Cliente conectado desde ${it.remoteSocketAddress}")
                val entrada = it.getInputStream().bufferedReader()
                val salida = PrintWriter(OutputStreamWriter(it.getOutputStream(), UTF_8), true)
                while (true) {
                    val linea = entrada.readLine() ?: break   // null: el cliente ha cerrado
                    salida.println(linea)                      // devuelve la misma línea
                }
                log("Cliente desconectado")
            }
        } catch (e: IOException) {
            log("Conexión rota: ${e.message}")
        }
    }
    // [/trozo]

    fun detener() = servidor.close()
}

fun main() {
    ServidorEco(5000).servir()
}
