package com.iesvb.psp.ut2.carrera

import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.thread

// Correcciones.kt · Tres formas de corregir la carrera del contador (apartado 5)
val cerrojoContador = Any()
var conSynchronized = 0
val lock = ReentrantLock()
var conLock = 0
val conAtomico = AtomicInteger()

fun incrementarSynchronized() {
    synchronized(cerrojoContador) { conSynchronized++ }
}

fun incrementarLock() {
    lock.lock()
    try {
        conLock++
    } finally {
        lock.unlock()                     // en un finally: se suelta pase lo que pase
    }
}

fun incrementarAtomico() {
    conAtomico.incrementAndGet()
}

// Lanza HILOS hilos que llaman VECES a la función de incremento que se indique
fun lanzar(tipo: String): Long {
    val inicio = System.currentTimeMillis()
    val hilos = ArrayList<Thread>()
    for (i in 1..HILOS) {
        hilos.add(thread {
            for (j in 1..VECES) {
                if (tipo == "synchronized") incrementarSynchronized()
                else if (tipo == "ReentrantLock") incrementarLock()
                else incrementarAtomico()
            }
        })
    }
    for (h in hilos) h.join()
    return System.currentTimeMillis() - inicio
}

fun main() {
    var ms = lanzar("synchronized")
    println("synchronized   $conSynchronized en $ms ms")
    ms = lanzar("ReentrantLock")
    println("ReentrantLock  $conLock en $ms ms")
    ms = lanzar("AtomicInteger")
    println("AtomicInteger  ${conAtomico.get()} en $ms ms")
}
