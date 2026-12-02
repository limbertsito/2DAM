package com.iesvb.psp.ut2.interbloqueo

import com.iesvb.psp.ut2.log
import java.util.concurrent.TimeUnit
import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.thread
import kotlin.random.Random

// SinInterbloqueo.kt · Dos formas de evitarlo: orden global y tryLock con tiempo (5.5)
class AlmacenSeguro(val nombre: String, var stock: Int) {
    val lock = ReentrantLock()
}

// 1) Orden global: todos bloquean primero el almacén cuyo nombre va antes en el alfabeto
fun traspasarEnOrden(origen: AlmacenSeguro, destino: AlmacenSeguro, unidades: Int) {
    var primero = origen
    var segundo = destino
    if (destino.nombre < origen.nombre) {
        primero = destino
        segundo = origen
    }
    synchronized(primero) {
        Thread.sleep(100)
        synchronized(segundo) {
            origen.stock -= unidades
            destino.stock += unidades
        }
    }
    log("traspaso hecho (orden global)")
}

// 2) tryLock: si no consigo el segundo cerrojo a tiempo, suelto el primero y reintento
fun traspasarConEspera(origen: AlmacenSeguro, destino: AlmacenSeguro, unidades: Int) {
    var intentos = 0
    var hecho = false
    while (!hecho) {
        intentos++
        if (origen.lock.tryLock(50, TimeUnit.MILLISECONDS)) {
            try {
                Thread.sleep(100)
                if (destino.lock.tryLock(50, TimeUnit.MILLISECONDS)) {
                    try {
                        origen.stock -= unidades
                        destino.stock += unidades
                        hecho = true
                    } finally {
                        destino.lock.unlock()
                    }
                }
            } finally {
                origen.lock.unlock()
            }
        }
        if (!hecho) Thread.sleep(Random.nextLong(10, 60))    // espera al azar para no chocar
    }
    log("traspaso hecho (tryLock) en $intentos intentos")
}

fun main() {
    val madrid = AlmacenSeguro("Madrid", 50)
    val leon = AlmacenSeguro("León", 50)
    val a = thread { traspasarEnOrden(madrid, leon, 10) }
    val b = thread { traspasarEnOrden(leon, madrid, 5) }
    a.join()
    b.join()
    val c = thread { traspasarConEspera(madrid, leon, 10) }
    val d = thread { traspasarConEspera(leon, madrid, 5) }
    c.join()
    d.join()
    log("stock final: Madrid ${madrid.stock}, León ${leon.stock}")
}
