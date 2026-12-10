package com.iesvb.psp.ut2.hilos

// Virtuales.kt · 10 000 tareas que esperan 1 s: hilos de plataforma frente a virtuales
// (apartados 1.4 y 7.4)

// Constante de nivel superior (fuera de cualquier clase). El _ solo facilita la lectura
val TAREAS = 10_000

// La tarea: una clase que implementa Runnable, la interfaz de "algo que un hilo ejecuta".
// Su único método, run(), es lo que hará el hilo. Aquí solo espera un segundo:
// no usa el procesador, que es justo el caso en que los hilos virtuales ayudan
class Espera : Runnable {
    override fun run() {
        Thread.sleep(1_000)      // duerme el hilo actual 1000 ms (estado TIMED_WAITING)
    }
}

fun main() {
    // Hora de inicio en milisegundos. Es var porque la reutilizamos en la segunda medida
    var inicio = System.currentTimeMillis()

    // 1) HILOS DE PLATAFORMA: cada uno es un hilo del sistema operativo
    val plataforma = ArrayList<Thread>()       // guardamos los hilos para esperarlos
    for (i in 1..TAREAS) {                     // 1..TAREAS: de 1 a 10 000, ambos incluidos
        // ofPlatform() prepara un hilo de plataforma; start(...) lo crea y lo arranca
        // con la tarea indicada. Devuelve el Thread, que añadimos a la lista
        plataforma.add(Thread.ofPlatform().start(Espera()))
    }
    // main no puede medir hasta que acaben todos: join() lo detiene hasta que h termina
    for (h in plataforma) {
        h.join()
    }
    // "$TAREAS" y "${...}" insertan valores en el texto (plantillas de cadena)
    println("Plataforma: $TAREAS hilos en ${System.currentTimeMillis() - inicio} ms")

    // 2) HILOS VIRTUALES: lo mismo, pero la JVM los monta sobre unos pocos hilos del sistema
    inicio = System.currentTimeMillis()
    val virtuales = ArrayList<Thread>()
    for (i in 1..TAREAS) {
        // Lo único que cambia: ofVirtual() en lugar de ofPlatform()
        virtuales.add(Thread.ofVirtual().start(Espera()))
    }
    for (h in virtuales) {
        h.join()
    }
    println("Virtuales:  $TAREAS hilos en ${System.currentTimeMillis() - inicio} ms")
}
