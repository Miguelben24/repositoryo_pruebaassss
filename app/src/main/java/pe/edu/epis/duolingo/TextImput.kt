// MainActivity.kt
package edu.pe.epis.duolingo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StateExample()
        }
    }
}

@Preview
@Composable
fun StateExample() {
    var cont by rememberSaveable { mutableStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Columna superior - botón abajo
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(onClick = { cont += 1 }) {
                Text(text = "Agregar")
            }
        }

        // Columna inferior - tareas arriba
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            for (i in 1..cont) {
                Text(
                    text = "Tarea $i",
                    fontSize = 16.sp,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        }
    }
}

@Preview
@Composable
fun MyStateHoisting() {
    var cont1 by rememberSaveable { mutableStateOf(1) }
    var cont2 by rememberSaveable { mutableStateOf(0) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        MyStateHoisting1(cont1, onClick = { cont1 += 2 })
        MyStateHoisting2(cont2, onClick = { cont2 += 2 })
    }
}

@Composable
fun MyStateHoisting1(cont: Int, onClick: () -> Unit) {
    Button(onClick = onClick) {
        Text(text = "Pulsar1")
    }
    Text(text = "He sido pulsado $cont veces")
}

@Composable
fun MyStateHoisting2(cont: Int, onClick: () -> Unit) {
    Button(onClick = onClick) {
        Text(text = "Pulsar2")
    }
    Text(text = "He sido pulsado $cont veces")
}