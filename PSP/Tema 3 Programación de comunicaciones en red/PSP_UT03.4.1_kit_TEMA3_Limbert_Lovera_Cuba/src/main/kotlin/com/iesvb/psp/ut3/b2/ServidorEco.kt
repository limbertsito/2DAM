package com.iesvb.psp.ut3.b2

import com.iesvb.psp.ut3.log
import java.io.IOException
import java.io.OutputStreamWriter
import java.io.PrintWriter
import java.net.InetAddress
import java.net.ServerSocket
import java.net.Socket
import java.net.SocketException
import kotlin.text.Charsets.UTF_8

// ServidorEco.kt · B2.2: devuelve cada línea que recibe, un cliente cada vez
class ServidorEco(puerto: Int = 5000) {
    // TODO 1: crea el ServerSocket(puerto, 50, InetAddress.getLoopbackAddress()): solo escucha en 127.0.0.1
    private val servidor: ServerSocket = ServerSocket(puerto,50, InetAddress
    val puerto: Int get() = servidor.localPort

    fun servir() {
        log("Servidor de eco escuchando en 127.0.0.1:$puerto")
        // TODO 2: mientras !servidor.isClosed: val cliente = servidor.accept() y atender(cliente)
        //   accept() lanza SocketException cuando el servidor se cierra: si servidor.isClosed es true,
        //   es normal; si no, vuelve a lanzarla (throw e)
    }

    private fun atender(cliente: Socket) {
        // TODO 3: cliente.use { … } dentro de un try que capture IOException (escribe «Conexión rota»)
        //   dentro: log de «Cliente conectado desde ${cliente.remoteSocketAddress}», entrada y salida
        //   como en el cliente, y un bucle: val linea = entrada.readLine() ?: break ; devolver la
        //   línea (cámbiala antes: por ejemplo, con .uppercase()) con salida.println(…)
        //   Al salir del bucle: log("Cliente desconectado")
    }

    fun detener() = servidor.close()
}

fun main() {
    ServidorEco(5000).servir()
}
