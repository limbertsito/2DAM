package com.iesvb.psp.ut3.b6

import com.iesvb.psp.ut3.log

// ServidorChat.kt · B6: el chat de la tienda (TCP, 127.0.0.1:5001). Aquí no hay esqueleto:
// solo la lista de lo que tiene que haber. Diseña tus clases (puedes usar este fichero y crear otros).
//
//   - ServerSocket en 127.0.0.1:5001 con un bucle de accept()          (B2.2)
//   - un hilo por cliente, con nombre («chat-1», «chat-2»…)            (B4.2)
//   - una lista de participantes segura entre hilos                    (UT2)
//   - difundir(texto): envía una línea a todos los conectados
//   - apodo: la primera línea que escribe cada cliente
//   - /salir: el cliente se despide; al irse (o al caerse) se le quita de la lista
//   - log(...) de cada alta, baja y mensaje, con el nombre del hilo
//   - KDoc de la clase: qué protege cada estructura compartida
fun main() {
    log("TODO: arranca el servidor del chat")
}
