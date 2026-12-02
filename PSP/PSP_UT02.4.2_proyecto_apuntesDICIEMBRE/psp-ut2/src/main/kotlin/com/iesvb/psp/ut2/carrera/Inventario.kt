package com.iesvb.psp.ut2.carrera

import kotlin.concurrent.thread

// Inventario.kt · La carrera en la tienda: varias cajas venden las últimas unidades (4.2)
class Inventario(var stock: Int) {
    // «Comprobar y luego actuar»: entre el if y la resta puede colarse otro hilo
    fun vender(): Boolean {
        if (stock > 0) {
            Thread.sleep(1)                // agranda la ventana entre comprobar y actuar
            stock--
            return true
        }
        return false
    }
}

fun main() {
    for (intento in 1..5) {
        val inventario = Inventario(100)
        val cajas = ArrayList<Thread>()
        for (i in 1..4) {
            cajas.add(thread {
                for (j in 1..50) inventario.vender()
            })
        }
        for (caja in cajas) caja.join()
        println("Intento $intento: stock final ${inventario.stock} (nunca debería bajar de 0)")
    }
}
