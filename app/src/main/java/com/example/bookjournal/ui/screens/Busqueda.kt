// En: F:/Proyecto/Proyecto/app/src/main/java/com/example/bookjournal/ui/screens/Busqueda.kt

package com.example.bookjournal.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.bookjournal.books.external.google.BookItem
import com.example.bookjournal.books.external.google.BusquedaViewModel


@Composable
fun PantallaBusqueda(
    navController: NavHostController,
    busquedaViewModel: BusquedaViewModel = viewModel() // Inyecta el ViewModel
) {
    var searchText by remember { mutableStateOf("") }
    val bookList = busquedaViewModel.bookList
    val isLoading = busquedaViewModel.isLoading

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 32.dp, start = 16.dp, end = 16.dp)
    ) {
        TextField(
            value = searchText,
            onValueChange = {
                searchText = it
                // Llama al ViewModel para buscar
                busquedaViewModel.onSearchTextChanged(searchText)
            },
            label = { Text("Buscar libros...") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading) {
            // Muestra un indicador de carga mientras se buscan los libros
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            // Muestra la lista de libros encontrados
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(bookList) { libro ->
                    LibroItem(libro = libro, onClick = {
                        // Aquí puedes navegar a la pantalla de detalles pasando el ID del libro
                        // navController.navigate("Detalles/${libro.id}")
                        println("Libro seleccionado: ${libro.volumeInfo.title}")
                    })
                }
            }
        }
    }
}

@Composable
fun LibroItem(libro: BookItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Aquí podrías mostrar la imagen del libro usando una librería como Coil
            // AsyncImage(model = libro.volumeInfo.imageLinks?.thumbnail, contentDescription = null)

            Column(modifier = Modifier.padding(start = 8.dp)) {
                Text(
                    text = libro.volumeInfo.title,
                    style = MaterialTheme.typography.titleMedium
                )
                libro.volumeInfo.authors?.let { authors ->
                    Text(
                        text = authors.joinToString(", "),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}
