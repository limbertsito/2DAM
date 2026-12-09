package com.example.laboratoriodecarteles.ui.vista

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.laboratoriodecarteles.R
import com.example.laboratoriodecarteles.ui.FondoValor
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun VistaPreviaCartel(
    titulo: String,
    colorFondo: FondoValor,
    fechaSeleccionada: LocalDate?,
    incluirFecha: Boolean,
    modifier: Modifier = Modifier
) {
    var colorRes = when (colorFondo) {
        FondoValor.INDIGO -> R.drawable.cartel_indigo
        FondoValor.TERRACOTA->R.drawable.cartel_terracota
    }
    val colorBase = if (colorFondo == FondoValor.INDIGO) Color(0xFF3F51B5) else Color(0xFFD84315)
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp),
        shape = RoundedCornerShape(15.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize()
                .background(colorBase)
        ) {
            Log.d("imagen",colorRes.toString())
            Image(
                painter = painterResource(colorRes),
                contentDescription = "Fondo de color",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                Text(
                    text = "AGENDA DEL CENTRO",
                    fontSize = 12.sp,
                    color = Color.White,
                    textAlign = TextAlign.Start
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (titulo.isNotBlank()) titulo else "Tu título aquí",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Start
                )

                if (incluirFecha && fechaSeleccionada != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = fechaSeleccionada.textoLargo(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White
                    )
                }
            }
        }
    }
}