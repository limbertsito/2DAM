package psp.examen.reservas

import java.util.concurrent.ArrayBlockingQueue
import java.util.concurrent.BlockingQueue
import java.util.concurrent.Callable
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import java.util.concurrent.Future
import java.util.concurrent.TimeUnit
import kotlin.collections.iterator
import kotlin.concurrent.thread

// EXAMEN UT2 · Sala de reservas. Completa los huecos marcados con TODO (P1 a P4 aquí; P2 en
// Sala.kt y P5 en Corrutinas.kt). Todo lo demás ya está hecho: no lo cambies.

/** Mensaje especial que avisa de que no habrá más peticiones. */
const val FIN = "#FIN"

/** Lo que hace un cliente: intenta reservar [intentos] veces y cuenta las que consigue. */
fun intentarReservas(sala: Sala, cliente: String, intentos: Int): Int {
    var conseguidas = 0
    for (i in 1..intentos) {
        if (sala.reservar(cliente)) {
            conseguidas++
        }
    }
    return conseguidas
}

/** Tarea para un Thread (no devuelve nada; deja el resultado en [conseguidas]). */
class TareaCliente(
    private val sala: Sala,
    private val cliente: String,
    private val intentos: Int
) : Runnable {
    var conseguidas = 0
        private set

    override fun run() {
        conseguidas = intentarReservas(sala, cliente, intentos)
    }
}

/** Tarea para un pool: devuelve cuántas reservas ha conseguido el cliente. */
class TareaConResultado(
    private val sala: Sala,
    private val cliente: String,
    private val intentos: Int
) : Callable<Int> {
    override fun call(): Int = intentarReservas(sala, cliente, intentos)
}

/**
 * P1a · Crea un hilo por cada cliente de [clientes] con una TareaCliente (con [intentos]
 * intentos), le pone de nombre "cliente-" y el nombre del cliente, lo ARRANCA y lo guarda.
 * Devuelve la lista de hilos, sin esperar a que terminen.
 */
fun lanzarClientes(sala: Sala, clientes: List<String>, intentos: Int): List<Thread> {
    // TODO P1a · Un Thread(tarea, nombre) por cliente. Arráncalo con start() (no con run()).
    val TareasClientes = mutableListOf<Thread>()
    for (cliente in clientes) {
        TareasClientes.add(thread(name = "cliente-${cliente}", start = true) {
            TareaCliente(sala, cliente, intentos)
        })
    }
    return TareasClientes
}

/** P1b · Espera a que terminen todos los hilos de [hilos]. */
fun esperarClientes(hilos: List<Thread>) {
    // TODO P1b · Espera a cada hilo con join().
    for (hilos in hilos) {
        hilos.join()
    }
}

/** P3a · El productor mete en [cola] todas las [peticiones] (nombres de cliente) y, al final, FIN. */
fun productor(cola: BlockingQueue<String>, peticiones: List<String>) {
    // TODO P3a · Con put(): si la cola está llena, el productor espera su turno. Al terminar,
    //   mete también FIN para avisar al consumidor.
    for (peticion in peticiones) {
        cola.put(peticion)

    }
    cola.put(FIN)
}

/**
 * P3b · El consumidor saca peticiones de [cola] y las reserva en [sala] hasta que recibe FIN.
 * Devuelve cuántas reservas se han confirmado (reservar devuelve true).
 */
fun consumidor(cola: BlockingQueue<String>, sala: Sala): Int {
    // TODO P3b · Con take(): si no hay nada, espera sin gastar CPU. Para cuando llegue FIN.
    var sala = cola.take()
    var reservas = 0
    while (!sala.equals(FIN)) {
        sala = cola.take()
        reservas++
    }
    return reservas
}

/** Ya hecho: un productor (en su hilo) y un consumidor (en el hilo actual) con una cola de 5. */
fun atenderConCola(sala: Sala, peticiones: List<String>): Int {
    val cola: BlockingQueue<String> = ArrayBlockingQueue(5)
    val hiloProductor = Thread({ productor(cola, peticiones) }, "productor")
    hiloProductor.start()
    val confirmadas = consumidor(cola, sala)
    hiloProductor.join()
    return confirmadas
}

/**
 * P4 · Reparte los [clientes] entre un pool de [hilos] hilos. Cada cliente es una tarea
 * (TareaConResultado) que devuelve cuántas reservas ha conseguido. Devuelve un mapa
 * cliente → reservas conseguidas, con los clientes en el orden de [clientes].
 */
fun reservarConPool(sala: Sala, clientes: List<String>, intentos: Int, hilos: Int): Map<String, Int> {
    // TODO P4 · 1) Crea el pool con Executors.newFixedThreadPool(hilos).
    //   2) Envía una TareaConResultado por cliente con submit() y guarda los Future.
    //   3) Recoge cada resultado con get(), en el orden de los clientes.
    //   4) Pase lo que pase, cierra el pool: shutdown() y espera con awaitTermination(5, SECONDS).
    var pool = Executors.newFixedThreadPool(hilos)

    var resultado = mutableListOf<Future<*>>()

    for (cliente in clientes) {
        var p = pool.submit {
            var r = TareaConResultado(sala, cliente, intentos)

        }
        resultado.add(p)

        pool.shutdown()
        pool.awaitTermination(5, TimeUnit.SECONDS)

    }
    for (t in resultado) {
        t.get()
    }

    return TODO("P4: reservar con un pool de hilos")
}
