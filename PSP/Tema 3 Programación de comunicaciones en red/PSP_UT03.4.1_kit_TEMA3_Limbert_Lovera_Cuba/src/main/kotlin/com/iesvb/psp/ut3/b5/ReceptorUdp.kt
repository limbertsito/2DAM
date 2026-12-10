package com.iesvb.psp.ut3.b5

import com.iesvb.psp.ut3.log
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress
import kotlin.text.Charsets.UTF_8

// ReceptorUdp.kt · B5.1: recibe datagramas en el puerto 5002 hasta que llega el texto FIN
class ReceptorUdp(puerto: Int = 5002) {
    // TODO 1: DatagramSocket(puerto, InetAddress.getLoopbackAddress())
    private val socket: DatagramSocket = TODO("crea el DatagramSocket")
    val puerto: Int get() = socket.localPort

    // Espera UN datagrama y devuelve su texto; lanza SocketTimeoutException si pasa tiempoMs
    fun recibir(tiempoMs: Int): String {
        // TODO 2: socket.soTimeout = tiempoMs
        // TODO 3: buffer = ByteArray(1024) y paquete = DatagramPacket(buffer, buffer.size)
        // TODO 4: socket.receive(paquete) (se queda esperando hasta que llega uno)
        // TODO 5: devuelve String(paquete.data, 0, paquete.length, UTF_8)
        //   (paquete.length, no buffer.size: si no, el texto saldría con basura detrás)
        return "TODO"
    }

    fun cerrar() = socket.close()
}

fun main() {
    val receptor = ReceptorUdp(5002)
    log("Receptor UDP escuchando en 127.0.0.1:${receptor.puerto}")
    while (true) {
        val texto = receptor.recibir(60_000)
        log("Recibido: $texto")
        if (texto == "FIN") break
    }
    receptor.cerrar()
}
