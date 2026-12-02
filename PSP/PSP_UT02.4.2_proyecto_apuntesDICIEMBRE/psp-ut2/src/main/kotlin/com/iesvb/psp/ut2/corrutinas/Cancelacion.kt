package com.iesvb.psp.ut2.corrutinas

import com.iesvb.psp.ut2.log
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeoutOrNull

// Cancelacion.kt · Cancelar, tiempo máximo y fallos en concurrencia estructurada (8.4)
fun main() {
    runBlocking {
        // 1) Cancelar una corrutina: se detiene en el siguiente punto de suspensión
        val seguimiento = launch {
            try {
                for (i in 1..100) {
                    delay(100)
                    log("posición del envío $i")
                }
            } catch (e: CancellationException) {
                log("seguimiento cancelado")
                throw e                               // hay que dejar pasar la cancelación
            }
        }
        delay(350)
        seguimiento.cancel()
        seguimiento.join()

        // 2) Tiempo máximo: el pago no responde en 300 ms y se obtiene null
        val pago = withTimeoutOrNull(300) {
            delay(1_000)
            "pago aceptado"
        }
        if (pago == null) log("resultado del pago: sin respuesta, se reintentará")
        else log("resultado del pago: $pago")

        // 3) Concurrencia estructurada: si una hija falla, se cancelan sus hermanas
        try {
            coroutineScope {
                launch {
                    delay(500)
                    log("este envío nunca se confirma")
                }
                launch {
                    delay(100)
                    throw IllegalStateException("dirección incorrecta")
                }
            }
        } catch (e: IllegalStateException) {
            log("el pedido falla entero: ${e.message}")
        }
    }
}
