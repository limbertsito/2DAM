package com.iesvb.psp.ut3.b4

import java.io.OutputStreamWriter
import java.io.PrintWriter
import java.net.InetAddress
import java.net.Socket
import kotlin.text.Charsets.UTF_8

// Carga.kt · Lanza N clientes a la vez contra la tienda (puerto 5003) y mide cuánto tarda en
// atenderlos a todos. Cada cliente se conecta, pregunta un precio, espera 1 segundo y se despide.
// Ya viene hecho. Uso: Carga [número de clientes]  (por defecto, 5)
fun main(args: Array<String>) {
    val n = if (args.isNotEmpty()) args[0].toInt() else 5
    val inicio = System.currentTimeMillis()
    val hilos = ArrayList<Thread>()
    for (i in 1..n) {
        hilos.add(Thread.ofVirtual().start { cliente(i, inicio) })
    }
    for (hilo in hilos) hilo.join()
    println("$n clientes atendidos en ${System.currentTimeMillis() - inicio} ms")
}

private fun cliente(i: Int, inicio: Long) {
    Socket(InetAddress.getLoopbackAddress(), 5003).use { socket ->
        socket.soTimeout = 20_000
        val entrada = socket.getInputStream().bufferedReader()
        val salida = PrintWriter(OutputStreamWriter(socket.getOutputStream(), UTF_8), true)
        entrada.readLine()                       // saludo: no llega hasta que el servidor te atiende
        salida.println("PRECIO 1")
        entrada.readLine()
        Thread.sleep(1000)                       // el cliente «piensa» un segundo
        salida.println("SALIR")
        entrada.readLine()
    }
    if (i <= 10) println("cliente $i terminado a los ${System.currentTimeMillis() - inicio} ms")
}
