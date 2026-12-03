# B6 guiado · El procesador de pedidos de la tienda

Ayuda opcional para el proyecto B6 del cuaderno. El escenario, lo que tiene que cumplir y la
tabla de pruebas siguen siendo los del cuaderno; aquí tienes las clases y funciones ya
declaradas y, dentro, los pasos numerados que debes completar.

## Cómo se instala

Copia la carpeta `src` de este zip **encima** de la de tu proyecto del kit (`psp-ut2`).
Añade tres ficheros al paquete `b6`, junto a `Catalogo.kt`, que no cambia:

| Fichero | Paso del cuaderno | Qué completas |
|---|---|---|
| `src/main/kotlin/…/b6/Almacen.kt` | 2 y 3 | `reservar`, `consultar` y `traspasar` |
| `src/test/kotlin/…/b6/AlmacenTest.kt` | 2 y 3 | Pruebas 3 y 5 de la tabla |
| `src/main/kotlin/…/b6/ProcesadorPedidos.kt` | 4 a 7 | Estadísticas, transportista, `procesar` y `main` |

Si ya habías empezado tu propio diseño con estos nombres, **no copies encima**: guarda antes
tus ficheros.

## Orden de trabajo

1. `Almacen.kt` y su prueba `ochoHilosNuncaVendenMasDeLoQueHay`. Pruébalo:
   `gradlew.bat test` (en Linux, `./gradlew test`).
2. `traspasar` y la prueba `traspasosEnSentidosContrariosNoSeBloquean`.
3. `ProcesadorPedidos.kt`, de arriba abajo. Ejecútalo con
   `gradlew.bat run -q -Pprograma=com.iesvb.psp.ut2.b6.ProcesadorPedidosKt`.
4. Repítelo al menos cinco veces: el informe tiene que decir «cuadra» siempre.
5. Mide con 1 y con 3 empaquetadores (cambia `EMPAQUETADORES` en `Catalogo.kt` solo para medir).

El proyecto compila desde el principio; las pruebas pasan sin comprobar nada hasta que
escribes sus `assert`. Lo que se valora del B6 es que sepas explicar **qué protege cada
cerrojo y por qué no hay interbloqueo**: escríbelo en el KDoc de cada clase.
