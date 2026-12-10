package com.iesvb.psp.ut3.b3

import com.iesvb.psp.ut3.log
import java.net.InetAddress
import java.net.ServerSocket
import java.net.SocketException

// ServidorTienda.kt · Servidor de la tienda en el puerto 5003: un cliente cada vez (ya hecho,
// salvo el cierre ordenado de B3.3)
class ServidorTienda(puerto: Int = 5003, private val tiempoEsperaMs: Int = 30_000) {
    private val servidor = ServerSocket(puerto, 50, InetAddress.getLoopbackAddress())
    val puerto: Int get() = servidor.localPort

    fun servir() {
        log("Tienda escuchando en 127.0.0.1:$puerto")
        while (!servidor.isClosed) {
            try {
                atenderCliente(servidor.accept(), tiempoEsperaMs)
            } catch (e: SocketException) {
                if (!servidor.isClosed) throw e
            }
        }
    }

    // TODO B3.3: cierra el ServerSocket. accept() lanzará SocketException y servir() terminará
    fun detener() {
    }
}

fun main(args: Array<String>) {
    // Opcional: segundos de espera máxima por cliente (por defecto, 30)
    val segundos = if (args.isNotEmpty()) args[0].toInt() else 30
    val tienda = ServidorTienda(5003, segundos * 1000)
    // TODO B3.3: Runtime.getRuntime().addShutdownHook(Thread { … }) que escriba «Cerrando la tienda...»,
    //   llame a tienda.detener() y escriba «Tienda cerrada»
    tienda.servir()
}
