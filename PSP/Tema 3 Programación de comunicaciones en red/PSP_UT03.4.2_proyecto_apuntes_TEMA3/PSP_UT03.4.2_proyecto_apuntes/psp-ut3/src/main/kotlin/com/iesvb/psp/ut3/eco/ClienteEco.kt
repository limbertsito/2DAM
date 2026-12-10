package com.iesvb.psp.ut3.eco

import java.io.OutputStreamWriter
import java.io.PrintWriter
import java.net.ConnectException
import java.net.InetAddress
import java.net.Socket
import kotlin.text.Charsets.UTF_8

// ClienteEco.kt · Cliente TCP: se conecta, envía una línea, lee la respuesta y se despide
// (apartado 5)
fun main(args: Array<String>) {
    val mensaje = if (args.isNotEmpty()) args[0] else "hola desde el cliente"
    // [trozo:cliente]
    try {
        Socket(InetAddress.getLoopbackAddress(), 5000).use { socket ->
            val entrada = socket.getInputStream().bufferedReader()
            val salida = PrintWriter(OutputStreamWriter(socket.getOutputStream(), UTF_8), true)
            salida.println(mensaje)                               // envía una línea
            println("Enviado: $mensaje")
            println("Recibido: ${entrada.readLine()}")            // espera la respuesta
        }
    } catch (e: ConnectException) {
        println("No he podido conectar: ${e.message}")
        println("¿Está arrancado el servidor en el puerto 5000?")
    }
    // [/trozo]
}
