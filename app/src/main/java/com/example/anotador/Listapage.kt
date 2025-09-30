package com.example.anotador

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.anotador.ui.theme.AnotadorTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Listapage(
    navController: NavController,
    listaDeTareas: SnapshotStateList<Tarea>
) {
    var showDialog by remember { mutableStateOf(false) }
    var titulo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var searchQuery by remember { mutableStateOf("") }

    // Dialogo para agregar tarea
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                Button(onClick = {
                    if (titulo.isNotBlank()) {
                        listaDeTareas.add(
                            Tarea(
                                titulo = titulo,
                                descripcion = descripcion
                            )
                        )
                        titulo = ""
                        descripcion = ""
                        showDialog = false
                    }
                }) {
                    Text("Guardar")
                }
            },
            dismissButton = {
                Button(onClick = { showDialog = false }) {
                    Text("Cancelar")
                }
            },
            title = { Text("Agregar tarea") },
            text = {
                Column {
                    Input(value = titulo, onValueChange = { titulo = it })
                    Input(value = descripcion, onValueChange = { descripcion = it })
                }
            }
        )
    }

    // Pantalla principal
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { BarraSuperior() },
        floatingActionButton = {
            AddButton(onAction = { showDialog = true })
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {

            // 🔎 Buscador
            TextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                placeholder = { Text("Buscar tarea...") }
            )

            // Filtrar tareas según el texto
            val tareasFiltradas = if (searchQuery.isBlank()) {
                listaDeTareas
            } else {
                listaDeTareas.filter {
                    it.titulo.contains(searchQuery, ignoreCase = true) ||
                            it.descripcion.contains(searchQuery, ignoreCase = true)
                }
            }

            LazyColumn {
                items(tareasFiltradas) { tarea ->
                    TareaRow(
                        tarea = tarea,
                        onAction = { id -> navController.navigate("detalle/$id") }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraSuperior() {
    TopAppBar(
        title = { Text(text = "Lista de tareas") },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.primary,
        )
    )
}

@Composable
fun AddButton(onAction: () -> Unit) {
    FloatingActionButton(onClick = { onAction() }) {
        Text(
            text = "+",
            style = MaterialTheme.typography.titleLarge
        )
    }
}

@Composable
fun Input(value: String, onValueChange: (value: String) -> Unit) {
    TextField(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 5.dp),
        value = value,
        onValueChange = { onValueChange(it) }
    )
}

@Composable
fun TareaRow(tarea: Tarea, onAction: (tarea: String) -> Unit) {
    Card(
        onClick = { onAction(tarea.id) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 5.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.secondary,
        )
    ) {
        Text(
            modifier = Modifier.padding(10.dp),
            text = tarea.titulo
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ListapagePreview() {
    AnotadorTheme {
        val listaDePrueba = remember { mutableStateListOf<Tarea>() }
        Listapage(
            navController = rememberNavController(),
            listaDeTareas = listaDePrueba
        )
    }
}
