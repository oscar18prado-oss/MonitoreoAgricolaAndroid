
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
import com.example.monitoreoagricola.database.PlagaEntity
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlagasScreen(onVolver: () -> Unit) {

    val context = LocalContext.current
    val dao = remember {
        MonitoreoDatabase.obtenerInstancia(context).monitoreoDao()
    }
    val scope = rememberCoroutineScope()

    var nombre by remember { mutableStateOf("") }
    var cultivo by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }
    var plagas by remember {
        mutableStateOf<List<PlagaEntity>>(emptyList())
    }

    LaunchedEffect(dao) {
        plagas = dao.obtenerPlagas()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoAplicacion)
            .padding(20.dp)
    ) {

        Text(
            text = "Registro de plagas",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = VerdePrincipal
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre de la plaga") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = cultivo,
            onValueChange = { cultivo = it },
            label = { Text("Cultivo afectado") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val nombreLimpio = nombre.trim()
                val cultivoLimpio = cultivo.trim()

                if (nombreLimpio.isEmpty() ||
                    cultivoLimpio.isEmpty()
                ) {
                    mensaje = "Completa todos los campos"
                } else {
                    scope.launch {
                        try {
                            dao.insertarPlaga(
                                PlagaEntity(
                                    nombre = nombreLimpio,
                                    cultivo = cultivoLimpio
                                )
                            )

                            plagas = dao.obtenerPlagas()
                            nombre = ""
                            cultivo = ""
                            mensaje = "Plaga registrada correctamente"
                        } catch (e: Exception) {
                            mensaje = "Error al guardar la plaga"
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
            Text("Registrar plaga")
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
            text = "Plagas registradas",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = VerdePrincipal
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(plagas) { plaga ->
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
                            text = plaga.nombre,
                            fontWeight = FontWeight.Bold,
                            color = VerdePrincipal
                        )
                        Text(
                            text = "Cultivo afectado: ${plaga.cultivo}"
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
