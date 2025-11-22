package com.example.bookjournal

import android.R.attr.checked
import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.leanback.widget.Row
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.bookjournal.books.external.google.BibliotecaViewModel
import com.example.bookjournal.books.external.google.BusquedaViewModel
import com.example.bookjournal.books.external.google.DetallesViewModel
import com.example.bookjournal.books.external.google.EstadoGlobalViewModel
import com.example.bookjournal.books.external.google.PerfilViewModel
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
                val perfilViewModel: PerfilViewModel =
                    PerfilViewModel(appContainer.provideLibroRepositorio())
                val bibliotecaViewModel: BibliotecaViewModel =
                    BibliotecaViewModel(appContainer.provideLibroRepositorio())
                val detallesViewModel: DetallesViewModel =
                    DetallesViewModel(appContainer.provideLibroRepositorio())
                val startDestination = Destination.BUSQUEDA
                val estadoGlobalViewModel: EstadoGlobalViewModel = viewModel()
                var selectedDestination by rememberSaveable { mutableIntStateOf(startDestination.ordinal) }
                var checked by remember { mutableStateOf(true) }
                var estadoSeleccionado by remember { mutableStateOf(Estatus.PENDIENTE) }
                var mostrandoDialogoBorrado by rememberSaveable { mutableStateOf(false) }


                Scaffold(
                    bottomBar = {
                        NavigationBar(
                            windowInsets = NavigationBarDefaults.windowInsets,
                            containerColor = MaterialTheme.colorScheme.secondary,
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
                                                imageVector = ImageVector.vectorResource(destination.icon),
                                                contentDescription = destination.contentDescription,
                                                tint = MaterialTheme.colorScheme.tertiary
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
                            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                                if (detallesViewModel.estaEnBiblioteca()) {

                                    //navega a la pantalla de review
                                    FloatingActionButton(
                                        onClick = {
                                            navController.navigate(Destination.REVIEW.route)
                                        }, containerColor = MaterialTheme.colorScheme.secondary

                                    ) {
                                        Icon(
                                            painter = painterResource(id = R.drawable.edit_note_24dp_1f1f1f_fill0_wght400_grad0_opsz24),
                                            contentDescription = "Review libro a la biblioteca"
                                        )
                                    }
                                }
                                //Añadir a categoria
                                FloatingActionButton(
                                    onClick = {
                                        detallesViewModel.addingBook(true)
                                    }, containerColor = Color(0xFF7a552f),

                                    contentColor = MaterialTheme.colorScheme.background

                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = "Añadir libro a la biblioteca"
                                    )
                                }
                                if (detallesViewModel.estaEnBiblioteca()) {
                                    //Borrar de la biblioteca
                                    FloatingActionButton(
                                        onClick = {
                                            mostrandoDialogoBorrado = true
                                        }, containerColor = MaterialTheme.colorScheme.error

                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Delete,
                                            contentDescription = "Borrar libro a la biblioteca"
                                        )
                                    }
                                }
                            }
                        }

                    }
                ) { contentPadding ->
                    val addingBook by detallesViewModel.addingBook.collectAsState()

                    //dialogo añadir
                    if (addingBook) {
                        AlertDialog(
                            onDismissRequest = {
                                detallesViewModel.addingBook(false)
                            },
                            title = {
                                Text("¿A qué lista quieres añadir este libro?")
                            },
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
                                        ) {
                                            RadioButton(
                                                selected = (estado == estadoSeleccionado),
                                                onClick = { estadoSeleccionado = estado },
                                                colors = RadioButtonDefaults.colors(
                                                    unselectedColor = Color(0xFF7a552f),
                                                    selectedColor = Color(0xFF7a552f)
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

                                    },
                                    colors = ButtonDefaults.textButtonColors(Color(0xFF7a552f))
                                ) {
                                    Text("Confirmar")
                                }
                            },
                            dismissButton = {
                                TextButton(
                                    onClick = {
                                        detallesViewModel.addingBook(false)
                                    },

                                    colors = ButtonDefaults.textButtonColors(Color(0xFF7a552f))
                                ) {
                                    Text("Cancelar")
                                }
                            },
                            containerColor = Color(0xFFFAF2E9),
                            titleContentColor = MaterialTheme.colorScheme.tertiary,
                            textContentColor = MaterialTheme.colorScheme.tertiary
                        )
                    }
                    //Dialogo Borrado
                    if (mostrandoDialogoBorrado) {

                        AlertDialog(
                            onDismissRequest = {
                                mostrandoDialogoBorrado = false
                            },
                            title = { Text("Confirmar Borrado") },
                            text = { Text("¿Estás seguro de que quieres borrar este libro de tu biblioteca?") },
                            confirmButton = {
                                TextButton(
                                    onClick = {
                                        detallesViewModel.borrarLibro()
                                        mostrandoDialogoBorrado = false
                                        navController.popBackStack()
                                    }
                                ) {
                                    Text("Borrar", color = MaterialTheme.colorScheme.error)
                                }
                            },
                            dismissButton = {
                                TextButton(
                                    onClick = {
                                        mostrandoDialogoBorrado = false
                                    },
                                    colors = ButtonDefaults.textButtonColors(Color(0xFF7a552f))
                                ) {
                                    Text("Cancelar")
                                }
                            }
                        )
                    }

                    AppNavHost(
                        navController,
                        busquedaViewModel,
                        detallesViewModel,
                        bibliotecaViewModel,
                        estadoGlobalViewModel,
                        perfilViewModel,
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