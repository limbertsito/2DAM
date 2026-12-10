package com.iesvb.psp.ut2.patrones

import com.iesvb.psp.ut2.log
import java.util.concurrent.CountDownLatch
import java.util.concurrent.Semaphore
import kotlin.concurrent.thread
import kotlin.random.Random

// Sincronizadores.kt · CountDownLatch y Semaphore (apartado 7.2)
fun main() {
    // CountDownLatch: la tienda no abre hasta que tres servicios estén listos
    val listos = CountDownLatch(3)
    for (servicio in arrayOf("pagos", "inventario", "envios")) {
        thread(name = servicio) {
            Thread.sleep(Random.nextLong(100, 400))   // cada servicio tarda lo suyo
            log("listo")
            listos.countDown()
        }
    }
    listos.await()
    log("los tres servicios están listos: abrimos")

    // Semaphore: solo hay 2 cajas, y 5 clientes quieren pagar
    val cajas = Semaphore(2)
    val clientes = ArrayList<Thread>()
    for (n in 1..5) {
        clientes.add(thread(name = "cliente-$n") {
            cajas.acquire()                           // espera si las dos cajas están ocupadas
            try {
                log("pagando (cajas libres: ${cajas.availablePermits()})")
                Thread.sleep(300)
            } finally {
                cajas.release()
            }
        })
    }
    for (c in clientes) c.join()
}
