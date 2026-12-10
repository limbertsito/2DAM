package com.iesvb.psp.ut3.udp

import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress
import java.net.SocketTimeoutException
import kotlin.text.Charsets.UTF_8

// PerdidaUdp.kt · Provoca la pérdida de datagramas: el emisor va más deprisa de lo que se
// lee (apartado 9.3)
fun main() {
    val receptor = DatagramSocket(0, InetAddress.getLoopbackAddress())
    // buffer de entrada pequeño: se llena enseguida
    receptor.receiveBufferSize = 8 * 1024
    receptor.soTimeout = 500

    // Emisor: 2000 datagramas numerados mientras nadie lee
    val enviados = 2000
    DatagramSocket().use { emisor ->
        for (n in 1..enviados) {
            val datos = "%04d ".format(n).plus("x".repeat(400)).toByteArray(UTF_8)
            val destino = InetAddress.getLoopbackAddress()
            emisor.send(DatagramPacket(datos, datos.size, destino, receptor.localPort))
        }
    }

    // Ahora se lee todo lo que ha sobrevivido, y se comprueba si llega en orden
    var recibidos = 0
    var anterior = 0
    var enOrden = true
    val buffer = ByteArray(1024)
    try {
        while (true) {
            val paquete = DatagramPacket(buffer, buffer.size)
            receptor.receive(paquete)
            val numero = String(paquete.data, 0, 4, UTF_8).toInt()
            if (numero < anterior) enOrden = false
            anterior = numero
            recibidos++
        }
    } catch (e: SocketTimeoutException) {
        // no llega nada más: hemos leído todo lo que quedaba en el buffer
    }
    receptor.close()
    println("Enviados: $enviados")
    println("Recibidos: $recibidos")
    println("Perdidos: ${enviados - recibidos}")
    println("Llegados en orden: $enOrden")
}
