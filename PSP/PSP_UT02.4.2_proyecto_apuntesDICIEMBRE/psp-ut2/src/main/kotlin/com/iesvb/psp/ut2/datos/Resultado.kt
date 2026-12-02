package com.iesvb.psp.ut2.datos

import com.iesvb.psp.ut2.log
import java.util.concurrent.Callable
import java.util.concurrent.FutureTask

// Resultado.kt · Un hilo que devuelve un valor: Callable y Future (apartado 3.2)

// Callable es como Runnable, pero su método call() devuelve un resultado
class CalcularTotal : Callable<Double> {
    override fun call(): Double {
        log("sumando los pedidos del día…")
        Thread.sleep(500)
        return 19.95 + 4.50 + 32.00
    }
}

fun main() {
    val tarea = FutureTask(CalcularTotal())    // FutureTask es a la vez Runnable y Future
    Thread(tarea, "contable").start()
    log("mientras tanto, main atiende a otro cliente")
    val total = tarea.get()                    // espera hasta que el resultado esté listo
    log("total del día: $total €")
}
