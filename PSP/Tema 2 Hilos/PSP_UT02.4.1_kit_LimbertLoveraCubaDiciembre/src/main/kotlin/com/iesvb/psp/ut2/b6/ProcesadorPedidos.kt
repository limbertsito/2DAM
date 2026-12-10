package com.iesvb.psp.ut2.b6

import com.iesvb.psp.ut2.log
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import java.util.concurrent.ArrayBlockingQueue
import java.util.concurrent.atomic.AtomicInteger
import kotlin.concurrent.thread
import kotlin.random.Random

// ProcesadorPedidos.kt · B6 guiado, pasos 4 a 7: estadísticas, cola, clientes,
// empaquetadores, transportista con corrutinas e informe final
// (código de partida: completa lo que indican los comentarios)

// producto y almacen son posiciones: PRODUCTOS[producto] y almacenes[almacen] (0 León, 1 Madrid)
class Pedido(val id: Int, val producto: Int, val unidades: Int, val almacen: Int)

val FIN = Pedido(-1, 0, 0, 0)                       // píldora venenosa (B4.1)

// Paso 4 · Estadísticas. Las cambian los tres empaquetadores a la vez: no se puede perder
// ninguna suma (B2.3). Usa AtomicInteger: incrementAndGet() suma 1, addAndGet(n) suma n.
// TODO: KDoc de la clase: ¿es segura entre hilos? ¿por qué?
class Estadisticas {
    val aceptados = AtomicInteger()

    // 1. Añade rechazados y traspasos, igual que aceptados
    // 2. Añade vendidas: un AtomicInteger por producto
    //    val vendidas = Array(PRODUCTOS.size) { AtomicInteger() }
    val rechazados = AtomicInteger()
    val traspasos = AtomicInteger()
    val vendidas = Array(PRODUCTOS.size) { AtomicInteger() }
}

// Paso 6 · Un transportista tarda entre 20 y 60 ms en contestar con su precio (céntimos).
suspend fun consultarTransportista(precio: Int): Int {
    delay(Random.nextLong(20, 60))
    return precio
}

// Consulta TRES transportistas A LA VEZ y devuelve el precio más barato (B5.2).
fun elegirTransportista(): Int {
    var mejor = 0
    runBlocking {
        // 3. Lanza las tres consultas con async { consultarTransportista(Random.nextInt(300, 600)) }
        // 4. Recoge los tres precios con await() y guarda en mejor el menor (minOf(x, y, z))
        val a = async { consultarTransportista(Random.nextInt(300, 600)) }
        val b = async { consultarTransportista(Random.nextInt(300, 600)) }

        val c = async { consultarTransportista(Random.nextInt(300, 600)) }
        val a2=a.await()
        val b2=b.await()
        val c2=c.await()
        var menor= minOf(a2,b2,c2)

        mejor = menor
    }
    return mejor
}

// Lo que hace un empaquetador con UN pedido (el escenario del cuaderno, puntos 1 a 4).
fun procesar(pedido: Pedido, almacenes: Array<Almacen>, estadisticas: Estadisticas) {
    val propio = almacenes[pedido.almacen]
    val otro = almacenes[1 - pedido.almacen]
    // 5. Intenta reservar en propio
    // 6. Si no ha podido, intenta traspasar(otro, propio, …) las unidades del pedido; si el
    //    traspaso sale bien, suma 1 a traspasos y vuelve a reservar en propio
    // 7. Si al final se ha aceptado: suma 1 a aceptados, suma las unidades a
    //    vendidas[pedido.producto], elige transportista y escribe con log() una línea como
    //    "pedido 12: 3 raton desde Leon, envío 342 céntimos"
    // 8. Si no: suma 1 a rechazados y escribe "pedido 12: sin stock de raton"
    var aceptado= propio.reservar(pedido.producto,pedido.unidades)
    if(!aceptado){
        if(traspasar(otro, propio,pedido.producto,pedido.unidades)){
            estadisticas.traspasos.incrementAndGet()
            aceptado=propio.reservar(pedido.producto,pedido.unidades)
        }
    }
    if (aceptado){
        estadisticas.aceptados.incrementAndGet()
        estadisticas.vendidas.
    }


}

fun main() {
    val inicio = System.currentTimeMillis()
    val almacenes = arrayOf(Almacen("Leon"), Almacen("Madrid"))
    val estadisticas = Estadisticas()
    val cola = ArrayBlockingQueue<Pedido>(10)       // cola limitada: como mucho 10 esperando
    val siguienteId = AtomicInteger()               // la comparten los clientes

    // Paso 5 · Empaquetadores: EMPAQUETADORES hilos que sacan pedidos de la cola
    val empaquetadores = ArrayList<Thread>()
    for (n in 1..EMPAQUETADORES) {
        empaquetadores.add(thread(name = "empaquetador-$n") {
            // 9. Saca un pedido con cola.take(); mientras no sea la píldora (pedido.id != FIN.id),
            //    llama a procesar(…) y saca el siguiente
        })
    }

    // Paso 5 · Clientes: CLIENTES hilos que hacen PEDIDOS_POR_CLIENTE pedidos cada uno
    val clientes = ArrayList<Thread>()
    for (c in 1..CLIENTES) {
        // 10. Lanza un hilo con nombre "cliente-$c" (añádelo a clientes) que, PEDIDOS_POR_CLIENTE
        //     veces, cree un Pedido con:
        //       id        siguienteId.incrementAndGet()
        //       producto  Random.nextInt(PRODUCTOS.size)
        //       unidades  Random.nextInt(1, 6)
        //       almacen   Random.nextInt(2)
        //     y lo meta con cola.put(pedido)
    }

    // 11. Cierre ordenado (B4.1): espera a todos los clientes (join), mete una píldora FIN por
    //     empaquetador y espera a todos los empaquetadores (join)

    // Paso 6 · Informe final
    println("=== Informe ===")
    println("Pedidos: ${CLIENTES * PEDIDOS_POR_CLIENTE}")
    println("Aceptados ${estadisticas.aceptados}")
    // 12. Escribe también rechazados y traspasos
    // 13. Para cada producto p (for sobre PRODUCTOS.indices):
    //       quedan   = almacenes[0].consultar(p) + almacenes[1].consultar(p)
    //       vendidas = estadisticas.vendidas[p].get()
    //       cuadra si quedan + vendidas == 2 * STOCK_INICIAL (y ningún almacén en negativo)
    //     y escribe una línea como "teclado  quedan  41 + vendidas  19 =  60 (cuadra)"
    // 14. Al final, "Comprobación: correcto" o "Comprobación: ERROR", con el tiempo en ms
    val ms = System.currentTimeMillis() - inicio
    println("Tiempo: $ms ms")
}
