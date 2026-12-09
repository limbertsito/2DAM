package com.example.laboratoriodecarteles.ui.vista

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ChkFecha(
    checked: Boolean,
    onCheckedChange : (Boolean) -> Unit,
    modifier: Modifier= Modifier
){
    Row(
        modifier = Modifier.fillMaxWidth()
            .padding(24.dp)
        ,Arrangement.Center,
        Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange=onCheckedChange
        )
        Spacer(Modifier.width(10.dp))
        Text("Incluir fecha: ")
    }

}