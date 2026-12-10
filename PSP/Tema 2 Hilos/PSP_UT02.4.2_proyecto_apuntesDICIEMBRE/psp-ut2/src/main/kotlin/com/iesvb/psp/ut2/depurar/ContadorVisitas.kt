package com.iesvb.psp.ut2.depurar

import java.util.concurrent.atomic.AtomicLong

/**
 * Cuenta las visitas a la tienda desde varios hilos a la vez.
 *
 * **Segura entre hilos** (*thread-safe*): sus métodos pueden llamarse a la vez desde cualquier
 * número de hilos sin sincronizar fuera, porque la cuenta es un [AtomicLong].
 */
class ContadorVisitas {
    val cuenta = AtomicLong()

    /** Registra una visita. No bloquea. */
    fun registrar() {
        cuenta.incrementAndGet()
    }

    /** Número de visitas registradas hasta ahora. */
    fun total(): Long {
        return cuenta.get()
    }
}
