package com.iesvb.psp.ut3.b2

import java.io.OutputStreamWriter
import java.io.PrintWriter
import java.net.ConnectException
import java.net.InetAddress
import java.net.Socket
import kotlin.text.Charsets.UTF_8

// ClienteEco.kt · B2.1: se conecta al puerto 5000, envía una línea y escribe la respuesta
fun main(args: Array<String>) {
    // TODO 1: el mensaje es el primer argumento (args[0]) o, si no hay, un texto tuyo
    val mensaje = "TODO"
    try {
        // TODO 2: abre un Socket a InetAddress.getLoopbackAddress() y el puerto 5000, con use { socket -> … }
        //   dentro: entrada = socket.getInputStream().bufferedReader()
        //           salida  = PrintWriter(OutputStreamWriter(socket.getOutputStream(), UTF_8), true)
        // TODO 3: envía el mensaje con salida.println(…) y escribe "Enviado: …"
        // TODO 4: lee la respuesta con entrada.readLine() y escribe "Recibido: …"
        println("TODO: completa el cliente ($mensaje)")
    } catch (e: ConnectException) {
        // TODO 5: escribe «No he podido conectar» con e.message y recuerda qué servidor falta
        println("No he podido conectar: ${e.message}")
    }
}
