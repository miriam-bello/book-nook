package com.example.bookjournal

import android.R.attr.checked
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.leanback.widget.Row
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.bookjournal.books.external.google.BibliotecaViewModel
import com.example.bookjournal.books.external.google.BusquedaViewModel
import com.example.bookjournal.books.external.google.DetallesViewModel
import com.example.bookjournal.books.external.google.EstadoGlobalViewModel
import com.example.bookjournal.books.model.Estatus
import com.example.bookjournal.books.persistencia.AppContainer
import com.example.bookjournal.ui.navegation.AppNavHost
import com.example.bookjournal.ui.navegation.Destination
import com.example.bookjournal.ui.theme.BookJournalTheme

class MainActivity : ComponentActivity() {
    // @SuppressLint("ViewModelConstructorInComposable")
    val appContainer by lazy { AppContainer(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BookJournalTheme {
                val navController = rememberNavController()
                val busquedaViewModel: BusquedaViewModel = viewModel()
                val bibliotecaViewModel: BibliotecaViewModel =
                    BibliotecaViewModel(appContainer.provideLibroRepositorio())
                val detallesViewModel: DetallesViewModel =
                    DetallesViewModel(appContainer.provideLibroRepositorio())
                val startDestination = Destination.BUSQUEDA
                val estadoGlobalViewModel: EstadoGlobalViewModel = viewModel()
                var selectedDestination by rememberSaveable { mutableIntStateOf(startDestination.ordinal) }
                var checked by remember { mutableStateOf(true) }
                var estadoSeleccionado by remember { mutableStateOf(Estatus.PENDIENTE) }

                Scaffold(
                    bottomBar = {
                        NavigationBar(
                            windowInsets = NavigationBarDefaults.windowInsets,
                            containerColor = MaterialTheme.colorScheme.primary
                            , contentColor = MaterialTheme.colorScheme.primary
                        ) {
                            Destination.entries.filter { entry ->
                                entry == Destination.BIBLIOTECA
                                        || entry == Destination.BUSQUEDA
                                        || entry == Destination.PERFIL
                            }
                                .forEachIndexed { index, destination ->
                                    NavigationBarItem(
                                        selected = selectedDestination == index,
                                        onClick = {
                                            navController.navigate(route = destination.route)
                                            selectedDestination = index
                                        },
                                        icon = {
                                            Icon(
                                                imageVector = destination.icon,
                                                contentDescription = destination.contentDescription,
                                                tint = MaterialTheme.colorScheme.secondary
                                            )
                                        },
                                        label = { Text(destination.label) }
                                    )
                                }
                        }
                    }, floatingActionButton = {
                        val pantallaActual by estadoGlobalViewModel.pantalla.collectAsState()
                        //no mostrar el boton en otras pantallas
                        if (pantallaActual == Destination.DETALLES) {
                            FloatingActionButton(
                                onClick = {
                                    detallesViewModel.addingBook(true)
                                },containerColor = MaterialTheme.colorScheme.onBackground,

                                // 2. Color del contenido (el ícono '+' en este caso)
                                contentColor = MaterialTheme.colorScheme.primary

                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Añadir libro a la biblioteca"
                                )
                            }
                        }

                    }
                ) { contentPadding ->
                    val addingBook by detallesViewModel.addingBook.collectAsState()
                    println("addingbook: " + addingBook)

                    if (addingBook) {
                        AlertDialog(
                            onDismissRequest = {
                                // Se ejecuta si el usuario pulsa fuera del diálogo
                                detallesViewModel.addingBook(false)
                            },
                            title = {
                                Text("¿A qué lista quieres añadir este libro?")
                            },
                            // 3. Reestructuramos el contenido del diálogo
                            text = {
                                val estados =
                                    listOf(Estatus.PENDIENTE, Estatus.LEYENDO, Estatus.LEIDO)
                                Column {
                                    estados.forEach { estado ->
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clickable { estadoSeleccionado = estado }
                                            // Para que toda la fila sea clickeable
                                        ) {
                                            RadioButton(
                                                selected = (estado == estadoSeleccionado),
                                                onClick = { estadoSeleccionado = estado },
                                                colors = RadioButtonDefaults.colors(unselectedColor = MaterialTheme.colorScheme.primary
                                                )
                                            )
                                            Text(
                                                text = estado.name,
                                                modifier = Modifier.padding(start = 8.dp)
                                            )
                                        }
                                    }
                                }
                            },


                            confirmButton = {
                                TextButton(
                                    onClick = {

                                        when (estadoSeleccionado) {

                                            Estatus.LEIDO -> {
                                                detallesViewModel.marcarLeido()
                                            }

                                            Estatus.PENDIENTE -> {
                                                detallesViewModel.marcarPendiente()
                                            }

                                            Estatus.LEYENDO -> {
                                                detallesViewModel.marcarLeyendo()
                                            }

                                        }

                                        detallesViewModel.addingBook(false)

                                    }
                                ) {
                                    Text("Confirmar")
                                }
                            },
                            dismissButton = {
                                TextButton(
                                    onClick = {
                                        detallesViewModel.addingBook(false)
                                    }
                                ) {
                                    Text("Cancelar")
                                }
                            },
                            containerColor = MaterialTheme.colorScheme.onBackground,
                            titleContentColor = MaterialTheme.colorScheme.primary,
                            textContentColor = MaterialTheme.colorScheme.primary
                        )
                    }

                    AppNavHost(
                        navController,
                        busquedaViewModel,
                        detallesViewModel,
                        bibliotecaViewModel,
                        estadoGlobalViewModel,
                        startDestination,
                        modifier = Modifier
                            .padding(contentPadding)
                            .fillMaxSize()
                            .wrapContentSize()
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BookJournalTheme {
        Greeting("Android")
    }
}