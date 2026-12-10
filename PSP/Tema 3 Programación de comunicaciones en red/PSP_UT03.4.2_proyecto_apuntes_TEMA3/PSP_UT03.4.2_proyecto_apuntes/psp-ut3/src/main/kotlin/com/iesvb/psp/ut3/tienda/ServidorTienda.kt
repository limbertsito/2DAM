package com.iesvb.psp.ut3.tienda

import com.iesvb.psp.ut3.log
import java.net.InetAddress
import java.net.ServerSocket
import java.net.SocketException

// ServidorTienda.kt · Servidor de la tienda en el puerto 5003: un cliente cada vez (apartado
// 7)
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

    // [trozo:detener]
    fun detener() = servidor.close()      // accept() lanza SocketException y el bucle termina
    // [/trozo]
}

// [trozo:main]
fun main(args: Array<String>) {
    // Opcional: segundos de espera máxima por cliente (por defecto, 30)
    val segundos = if (args.isNotEmpty()) args[0].toInt() else 30
    val tienda = ServidorTienda(5003, segundos * 1000)
    // Cierre ordenado: al pulsar Ctrl+C (o terminar el proceso) la JVM ejecuta este hilo
    Runtime.getRuntime().addShutdownHook(Thread {
        log("Cerrando la tienda...")
        tienda.detener()
        log("Tienda cerrada")
    })
    tienda.servir()
}
// [/trozo]
