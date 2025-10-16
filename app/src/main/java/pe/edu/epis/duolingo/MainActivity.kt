package edu.pe.epis.duolingo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PerfilUsuario()
        }
    }
}

@Composable
fun PerfilUsuario() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Red),
        contentAlignment = Alignment.Center  //ayuda a posicionar el contenido dentro del box
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.Gray,
            ),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(all = 30.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Miguel Angel Benito Chambi",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Red
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Estudio en la carrera de Ingeniería de Sistemas en la Universidad " +
                            "Nacional del Altiplano en la ciudad de Puno " +
                            "Me gusta la parte de la programación y el aprendizaje de nuevas tecnologías."+
                    "Nacional del Altiplano en la ciudad de Puno " +"Nacional del Altiplano en la ciudad de Puno " +"Nacional del Altiplano en la ciudad de Puno " +
                            "Nacional del Altiplano en la ciudad de Puno " +"Nacional del Altiplano en la ciudad de Puno " +"Nacional del Altiplano en la ciudad de Puno " +"Nacional del Altiplano en la ciudad de Puno " +"Nacional del Altiplano en la ciudad de Puno " +"Nacional del Altiplano en la ciudad de Puno ",
                    fontSize = 18.sp,
                    color = Color.Black,
                    lineHeight = 24.sp
                )
            }
        }
    }
}

@Preview(
    showSystemUi = true,
    showBackground = true,
    device = Devices.PIXEL_2
)
@Composable
fun PreviewPerfilUsuario() {
    PerfilUsuario()
}
