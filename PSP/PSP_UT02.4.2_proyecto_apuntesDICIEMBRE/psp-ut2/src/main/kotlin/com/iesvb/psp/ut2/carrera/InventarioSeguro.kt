package com.iesvb.psp.ut2.carrera

import kotlin.concurrent.thread

// InventarioSeguro.kt · La sección crítica completa, protegida con @Synchronized (5.1)
class InventarioSeguro(var stock: Int) {
    // Comprobar y restar, en una sola operación: un hilo cada vez
    @Synchronized
    fun vender(): Boolean {
        if (stock > 0) {
            Thread.sleep(1)
            stock--
            return true
        }
        return false
    }
}

fun main() {
    for (intento in 1..5) {
        val inventario = InventarioSeguro(100)
        val cajas = ArrayList<Thread>()
        for (i in 1..4) {
            cajas.add(thread {
                for (j in 1..50) inventario.vender()
            })
        }
        for (caja in cajas) caja.join()
        println("Intento $intento: stock final ${inventario.stock}")
    }
}
