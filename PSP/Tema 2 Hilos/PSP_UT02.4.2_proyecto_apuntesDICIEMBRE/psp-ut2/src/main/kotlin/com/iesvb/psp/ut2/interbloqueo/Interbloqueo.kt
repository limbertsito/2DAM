package com.iesvb.psp.ut2.interbloqueo

import com.iesvb.psp.ut2.log
import kotlin.concurrent.thread

// Interbloqueo.kt · Dos hilos que se esperan para siempre (apartado 4.3)
// Un traspaso de stock entre almacenes bloquea primero el origen y después el destino.
class Almacen(val nombre: String, var stock: Int)

fun traspasar(origen: Almacen, destino: Almacen, unidades: Int) {
    synchronized(origen) {
        log("tengo ${origen.nombre}, quiero ${destino.nombre}")
        Thread.sleep(100)                            // da tiempo a que el otro hilo bloquee
        synchronized(destino) {
            origen.stock -= unidades
            destino.stock += unidades
        }
    }
}

fun main() {
    val madrid = Almacen("Madrid", 50)
    val leon = Almacen("León", 50)
    val a = thread(name = "camion-1") { traspasar(madrid, leon, 10) }
    val b = thread(name = "camion-2") { traspasar(leon, madrid, 5) }
    a.join(2_000)                                    // espera como mucho 2 s a cada uno
    b.join(2_000)
    if (a.isAlive && b.isAlive) log("interbloqueo: los dos siguen esperando")
    // Con -Desperar el proceso sigue vivo para poder hacer un volcado de hilos (apartado 9.2)
    if (System.getProperty("esperar") != null) Thread.sleep(Long.MAX_VALUE)
    Runtime.getRuntime().halt(0)                     // termina aunque haya hilos bloqueados
}
