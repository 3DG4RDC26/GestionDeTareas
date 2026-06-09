package ni.edu.uam.gestiotareas.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import ni.edu.uam.gestiotareas.model.Tarea


@Composable
fun MainScreen() {

    var titulo by remember { mutableStateOf("") }
    var contador by remember { mutableStateOf(1) }

    val tareas = remember {
        mutableStateListOf<Tarea>()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Gestión de Tareas",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título de la tarea") },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("campoTitulo")
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {

                if (titulo.isNotBlank()) {

                    tareas.add(
                        Tarea(
                            id = contador,
                            titulo = titulo
                        )
                    )

                    contador++
                    titulo = ""
                }
            },
            modifier = Modifier.testTag("btnAgregar")
        ) {
            Text("Agregar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Pendientes: ${tareas.count { !it.completada }}",
            modifier = Modifier.testTag("txtPendientes")
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            items(tareas) { tarea ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Column {

                            Text(text = tarea.titulo)

                            Text(
                                text =
                                    if (tarea.completada)
                                        "Completada"
                                    else
                                        "Pendiente"
                            )
                        }

                        Row {

                            Button(
                                onClick = {
                                    tarea.completada = true
                                }
                            ) {
                                Text("✓")
                            }

                            Spacer(
                                modifier = Modifier.width(8.dp)
                            )

                            Button(
                                onClick = {
                                    tareas.remove(tarea)
                                }
                            ) {
                                Text("X")
                            }
                        }
                    }
                }
            }
        }
    }
}