package com.iesvb.psp.ut2.b6

// Almacen.kt · B6 guiado, pasos 2 y 3: el almacén y los traspasos
// (código de partida: completa lo que indican los comentarios)

// TODO (paso 11 de la tabla de pruebas): escribe aquí el KDoc de la clase (/** … */).
// Di si es segura entre hilos y qué cerrojo protege el stock.
class Almacen(val nombre: String) {
    // Una posición por producto del catálogo: stock[0] es el de PRODUCTOS[0], …
    var stock = IntArray(PRODUCTOS.size)

    init {
        // 1. Pon STOCK_INICIAL unidades en cada posición de stock (un for sobre stock.indices)
        for (i in stock.indices){
            stock[i]= STOCK_INICIAL
        }
    }

    // Resta las unidades si hay suficientes y devuelve true; si no hay, no toca nada y
    // devuelve false. Comprobar y restar tienen que ser UNA sola operación (B2.3):
    // ¿qué pasa si dos hilos comprueban a la vez que queda 1 unidad?
    // 2. Protege la función con el cerrojo del propio almacén (@Synchronized, como en B2.3)
    @Synchronized
    fun reservar(producto: Int, unidades: Int): Boolean {
        // 3. Si stock[producto] >= unidades: réstalas y devuelve true
        // 4. Si no, devuelve false
        if(stock[producto]>=unidades){
            stock[producto]-=unidades
            return true
        }
        return false
    }

    // Devuelve las unidades que quedan de un producto.
    // 5. Protégela con el mismo cerrojo: así nunca lee un valor a medio cambiar
    @Synchronized
    fun consultar(producto: Int): Int {

        return stock[producto]
    }
}

// Mueve unidades de origen a destino si origen tiene bastantes; devuelve true si lo hace.
// Tiene que bloquear LOS DOS almacenes, y siempre en el mismo orden (B3.3), para que un
// traspaso León → Madrid y otro Madrid → León a la vez no se interbloqueen.
fun traspasar(origen: Almacen, destino: Almacen, producto: Int, unidades: Int): Boolean {
    // 6. Decide qué almacén se bloquea primero con un criterio fijo, por ejemplo el nombre
    //    en orden alfabético: var primero = origen; var segundo = destino; y si
    //    destino.nombre < origen.nombre, intercámbialos
    // 7. synchronized(primero) { synchronized(segundo) { … } }
    // 8. Dentro: si origen.stock[producto] >= unidades, resta en origen, suma en destino
    //    y devuelve true; si no, devuelve false
    var primero=origen
    var segundo = destino
    if(destino.nombre<origen.nombre){
        primero=destino
        segundo=origen
    }
    synchronized(primero){
        synchronized(segundo){
            if (origen.stock[producto]>=unidades) {
                origen.stock[producto] -= unidades
                destino.stock[producto] += unidades
                return true
            }
        }
    }
    return false
}
