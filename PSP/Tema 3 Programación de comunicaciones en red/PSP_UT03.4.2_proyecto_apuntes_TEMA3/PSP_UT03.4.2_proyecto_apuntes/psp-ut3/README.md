# psp-ut3 · Ejemplos de la UT3 de PSP (comunicaciones en red)

Proyecto Gradle (Kotlin DSL) con JDK 21, Kotlin 2.4.20 y Gradle 9.8.0 (wrapper incluido).
Todo escucha solo en `127.0.0.1`. Cada programa se ejecuta por separado:

```bash
./gradlew run -q -Pprograma=com.iesvb.psp.ut3.eco.ServidorEcoKt      # Windows: .\gradlew.bat ...
./gradlew test                                                       # pruebas (puertos libres)
```

| Paquete | Programas | Puerto |
|---|---|---|
| `eco` | `ServidorEco`, `ClienteEco` | TCP 5000 |
| `tienda` | `ServidorTienda`, `ClienteTienda` (protocolo de líneas: PRODUCTOS, PRECIO id, STOCK id, SALIR) | TCP 5003 |
| `multihilo` | `ServidorBloqueante` (falla a propósito), `ServidorHiloPorCliente`, `ServidorPool` | TCP 5003 |
| `udp` | `ReceptorUdp`, `EmisorUdp`, `PerdidaUdp` | UDP 5002 |
| `depurar` | `SinFlush` | (puerto libre) |

Los servidores de `tienda` y `multihilo` usan el mismo puerto: arranca solo uno cada vez.
Se prueban con `nc 127.0.0.1 5003` (Windows: `ncat`). Para parar un servidor: Ctrl+C.
