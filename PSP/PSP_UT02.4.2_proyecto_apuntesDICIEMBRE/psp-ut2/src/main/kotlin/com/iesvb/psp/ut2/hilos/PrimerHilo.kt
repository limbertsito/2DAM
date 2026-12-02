package com.iesvb.psp.ut2.hilos

import com.iesvb.psp.ut2.log
import kotlin.concurrent.thread

// PrimerHilo.kt · Dos formas de crear un hilo y esperar a que termine (apartado 2.2)

// 1) Una clase que implementa Runnable: su método run() es el código del hilo
class Saludo(val texto: String) : Runnable {
    override fun run() {
        log(texto)
    }
}

fun main() {
    val h1 = Thread(Saludo("hola desde un Runnable"), "hilo-1")
    val h2 = Thread(Saludo("hola desde otro Runnable"), "hilo-2")
    h1.start()
    h2.start()

    // 2) La función thread de Kotlin: crea el hilo con el código entre llaves y lo arranca
    val h3 = thread(name = "hilo-3") {
        log("hola desde thread")
    }

    log("main sigue sin esperar")
    h1.join()                      // espera a que termine cada hilo
    h2.join()
    h3.join()
    log("los tres han terminado")
}
