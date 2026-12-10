package com.iesvb.psp.ut3.udp

import com.iesvb.psp.ut3.log
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress
import kotlin.text.Charsets.UTF_8

// ReceptorUdp.kt · Recibe datagramas en el puerto 5002 hasta que llega el texto FIN
// (apartado 9)
class ReceptorUdp(puerto: Int = 5002) {
    private val socket = DatagramSocket(puerto, InetAddress.getLoopbackAddress())
    val puerto: Int get() = socket.localPort

    // [trozo:recibir]
    // Espera UN datagrama y devuelve su texto. Lanza SocketTimeoutException si pasa tiempoMs
    // sin recibir nada.
    fun recibir(tiempoMs: Int): String {
        socket.soTimeout = tiempoMs
        // un datagrama más grande se recorta
        val buffer = ByteArray(1024)
        val paquete = DatagramPacket(buffer, buffer.size)
        // bloquea hasta que llega un datagrama
        socket.receive(paquete)
        return String(paquete.data, 0, paquete.length, UTF_8)
    }
    // [/trozo]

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
