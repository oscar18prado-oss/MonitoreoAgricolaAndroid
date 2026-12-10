
package com.example.monitoreoagricola

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.monitoreoagricola.database.MonitoreoDatabase
import com.example.monitoreoagricola.database.MonitoreoEntity
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MonitoreosScreen(onVolver: () -> Unit) {

    val context = LocalContext.current
    val dao = remember {
        MonitoreoDatabase.obtenerInstancia(context).monitoreoDao()
    }
    val scope = rememberCoroutineScope()

    var cultivo by remember { mutableStateOf("") }
    var observacion by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    var monitoreos by remember {
        mutableStateOf<List<MonitoreoEntity>>(emptyList())
    }

    val formatoFecha = remember {
        SimpleDateFormat(
            "dd/MM/yyyy HH:mm",
            Locale.getDefault()
        )
    }

    LaunchedEffect(dao) {
        monitoreos = dao.obtenerMonitoreos()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoAplicacion)
            .padding(20.dp)
    ) {

        Text(
            text = "Registro de monitoreos",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = VerdePrincipal
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = cultivo,
            onValueChange = { cultivo = it },
            label = { Text("Cultivo monitoreado") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = observacion,
            onValueChange = { observacion = it },
            label = { Text("Observación del monitoreo") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = false
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val cultivoLimpio = cultivo.trim()
                val observacionLimpia = observacion.trim()

                if (cultivoLimpio.isEmpty() ||
                    observacionLimpia.isEmpty()
                ) {
                    mensaje = "Completa todos los campos"
                } else {
                    scope.launch {
                        try {
                            dao.insertarMonitoreo(
                                MonitoreoEntity(
                                    cultivo = cultivoLimpio,
                                    observacion = observacionLimpia,
                                    fecha = System.currentTimeMillis()
                                )
                            )

                            monitoreos = dao.obtenerMonitoreos()
                            cultivo = ""
                            observacion = ""
                            mensaje = "Monitoreo registrado correctamente"

                        } catch (e: Exception) {
                            mensaje = "Error al guardar el monitoreo"
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = VerdePrincipal
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Registrar monitoreo")
        }

        if (mensaje.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = mensaje,
                color = VerdePrincipal
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Monitoreos registrados",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = VerdePrincipal
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(monitoreos) { monitoreo ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp)
                    ) {

                        Text(
                            text = monitoreo.cultivo,
                            fontWeight = FontWeight.Bold,
                            color = VerdePrincipal
                        )

                        Text(
                            text = "Observación: ${monitoreo.observacion}"
                        )

                        Text(
                            text = "Fecha: ${
                                formatoFecha.format(
                                    Date(monitoreo.fecha)
                                )
                            }",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onVolver,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver al menú")
        }
    }
}
