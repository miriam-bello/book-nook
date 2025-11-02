package com.example.bookjournal

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.bookjournal.books.external.google.BusquedaViewModel
import com.example.bookjournal.books.external.google.DetallesViewModel
import com.example.bookjournal.books.external.google.EstadoGlobalViewModel
import com.example.bookjournal.ui.navegation.AppNavHost
import com.example.bookjournal.ui.navegation.Destination
import com.example.bookjournal.ui.theme.BookJournalTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("ViewModelConstructorInComposable")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BookJournalTheme {
                val navController = rememberNavController()
                val busquedaViewModel = BusquedaViewModel()
                val detallesViewModel = DetallesViewModel()
                val startDestination = Destination.BUSQUEDA
                val estadoGlobalViewModel = EstadoGlobalViewModel()
                var selectedDestination by rememberSaveable { mutableIntStateOf(startDestination.ordinal) }

                Scaffold(
                    bottomBar = {
                        NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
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
                                                destination.icon,
                                                contentDescription = destination.contentDescription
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
                                    // TODO: Aquí iría la lógica para añadir el libro a tu biblioteca
                                    println("Botón flotante pulsado")
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Añadir libro a la biblioteca"
                                )
                            }
                        }

                    }
                ) { contentPadding ->
                    AppNavHost(
                        navController, busquedaViewModel, detallesViewModel, estadoGlobalViewModel,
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