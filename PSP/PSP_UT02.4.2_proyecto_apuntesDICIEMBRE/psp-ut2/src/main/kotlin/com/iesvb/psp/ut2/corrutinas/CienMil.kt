a>zpackage com.iesvb.psp.ut2.corrutinas

import com.iesvb.psp.ut2.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

// CienMil.kt · 100 000 corrutinas que esperan 1 s cada una (apartado 8.1)
fun main() {
    val inicio = System.currentTimeMillis()
    runBlocking {
        for (i in 1..100_000) {
            launch {
                delay(1_000)
                if (i == 100_000) log("soy la última corrutina")
            }
        }
    }
    println("100000 corrutinas en ${System.currentTimeMillis() - inicio} ms")
}
