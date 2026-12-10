
package com.example.monitoreoagricola

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Colores principales de la aplicación
val VerdePrincipal = Color(0xFF164F3B)
val FondoAplicacion = Color(0xFFF5F7F6)

// Actividad principal
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                MonitoreoAgricolaApp()
            }
        }
    }
}

// Control de navegación
@Composable
fun MonitoreoAgricolaApp() {

    var pantalla by remember {
        mutableStateOf("menu")
    }

    when (pantalla) {

        "cultivos" -> {
            CultivosScreen(
                onVolver = {
                    pantalla = "menu"
                }
            )
        }

        "plagas" -> {
            PlagasScreen(
                onVolver = {
                    pantalla = "menu"
                }
            )
        }

        "enfermedades" -> {
            EnfermedadesScreen(
                onVolver = {
                    pantalla = "menu"
                }
            )
        }

        "monitoreos" -> {
            MonitoreosScreen(
                onVolver = {
                    pantalla = "menu"
                }
            )
        }

        else -> {
            MenuPrincipal(
                onSeleccionar = { destino ->
                    pantalla = destino
                }
            )
        }
    }
}

// Pantalla del menú principal
@Composable
fun MenuPrincipal(
    onSeleccionar: (String) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoAplicacion)
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(
            modifier = Modifier.height(35.dp)
        )

        // Título de la aplicación
        Text(
            text = "MONITOREO AGRÍCOLA",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = VerdePrincipal,
            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        // Descripción
        Text(
            text = "Sistema de monitoreo integrado de plagas y enfermedades en cultivos agrícolas",
            fontSize = 15.sp,
            color = Color.DarkGray,
            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.height(40.dp)
        )

        Text(
            text = "MENÚ PRINCIPAL",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = VerdePrincipal
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        // Botón Cultivos
        Button(
            onClick = {
                onSeleccionar("cultivos")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = VerdePrincipal
            )
        ) {
            Text(
                text = "Cultivos",
                fontSize = 17.sp
            )
        }

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        // Botón Plagas
        Button(
            onClick = {
                onSeleccionar("plagas")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = VerdePrincipal
            )
        ) {
            Text(
                text = "Plagas",
                fontSize = 17.sp
            )
        }

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        // Botón Enfermedades
        Button(
            onClick = {
                onSeleccionar("enfermedades")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = VerdePrincipal
            )
        ) {
            Text(
                text = "Enfermedades",
                fontSize = 17.sp
            )
        }

        Spacer(
            modifier = Modifier.height(14.dp)
        )

        // Botón Monitoreos
        Button(
            onClick = {
                onSeleccionar("monitoreos")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = VerdePrincipal
            )
        ) {
            Text(
                text = "Monitoreos",
                fontSize = 17.sp
            )
        }

        Spacer(
            modifier = Modifier.weight(1f)
        )

        // Pie de página
        Text(
            text = "Proyecto formativo SENA",
            fontSize = 13.sp,
            color = Color.Gray
        )
    }
}
