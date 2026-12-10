# Examen UT2 · Respuestas (P6)

Nombre y apellidos:

Contesta debajo de cada pregunta, con tus palabras y pensando en **tu** código.

## 1. La sección crítica (P2)

En `Sala.reservar` hay dos pasos que deben hacerse juntos. ¿Cuáles son y qué pasaba, con varios
hilos, cuando se hacían por separado? ¿Por qué no basta con cambiar `ocupadas` por un
`AtomicInteger` y dejar el resto igual?
- Todo el proceso de la suma que consta de 3 parte, leer el dato, sumar y escribir debe protegerse
- El probrema esta que mientras un hilo puede estar trabajando directamente con una variable esta puede estar siendo
- modificada por otro hilo trabajando asi ambos con el mismo valor , cuyo resultado final se verá afectado.
- En este caso vender mas de 50 plazas.
- porque tambien entra en juego que se verifique que lo vendido sea menor o igual que la capacidad, es decir que cada hilo
- lo vaya comprobando uno  a uno
## 2. La cola y el mensaje FIN (P3)

En `atenderConCola` la cola admite como mucho 5 peticiones. ¿Qué le pasa al productor cuando se
llena y qué ventaja tiene? ¿Qué le ocurriría al consumidor si el productor no enviara nunca `FIN`?
-Cuando se llena espera, a que haya algun hueco vacio , la ventaja es que existe un orden, y se limita el numero de acciones, es decir las acciones 
-estan controladas, manda el FIN para avisar al consumidor que no existen mas y salga de bucle
## 3. Cerrar el pool (P4)

Quita temporalmente el `shutdown()` de `reservarConPool` y ejecuta `main`: copia lo que ocurre al
final y explica por qué (pista: los hilos del pool no son *daemon*). Vuelve a dejarlo bien.
¿Cómo lo comprobarías con un volcado de hilos (`jstack` o la vista de hilos del depurador)?
- Si quitamos el shutdown no cerrariamos el pool 
-Mediante el id añadiendo al espacio del VM -Desperar

