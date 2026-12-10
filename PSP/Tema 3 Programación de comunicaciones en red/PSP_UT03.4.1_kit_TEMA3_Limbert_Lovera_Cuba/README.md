# UT3 · Comunicaciones en red

Proyecto de prácticas de la unidad. Cada bloque del cuaderno tiene su paquete (`b2`, `b3`… `b6`).
Los ficheros con «TODO» son el esqueleto que completas; los demás ya vienen hechos.
Todo escucha solo en `127.0.0.1`.

## Cómo ejecutar

- Desde IntelliJ: el triángulo verde junto a `fun main()` de cada programa.
- Desde la terminal: `gradlew.bat run -q -Pprograma=com.iesvb.psp.ut3.b2.ServidorEcoKt` (en Linux, `./gradlew`).
- Pruebas: `gradlew.bat test`.

| Paquete | Programas | Puerto |
|---|---|---|
| `b2` | `ServidorEco`, `ClienteEco` | TCP 5000 |
| `b3` | `ServidorTienda`, `ClienteTienda` | TCP 5003 |
| `b4` | `ServidorBloqueante`, `ServidorHiloPorCliente`, `ServidorPool`, `Carga` | TCP 5003 |
| `b5` | `ReceptorUdp`, `EmisorUdp`, `PerdidaUdp` | UDP 5002 |
| `b6` | `ServidorChat`, `ClienteChat` | TCP 5001 |

## Notas

Este fichero es tuyo: apunta aquí lo que te sirva (cómo has resuelto cada bloque, el diseño del
chat de B6, dudas para clase…). No se entrega.
