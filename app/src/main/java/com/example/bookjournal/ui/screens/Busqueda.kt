package com.example.bookjournal.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.bookjournal.books.external.google.BookItem
import com.example.bookjournal.books.external.google.BusquedaViewModel
import com.example.bookjournal.books.external.google.DetallesViewModel


@Composable
fun PantallaBusqueda(
    modifier: Modifier,
    navController: NavHostController,
    busquedaViewModel: BusquedaViewModel,
    detallesViewModel: DetallesViewModel// Inyecta el ViewModel){}
) {
    var searchText by remember { mutableStateOf("") }
    val bookList = busquedaViewModel.bookList
    val isLoading = busquedaViewModel.isLoading

    LaunchedEffect(Unit) {
        if (bookList.isEmpty()) {
            // Llama a la nueva función del ViewModel para obtener novedades "destacadas"
            busquedaViewModel.loadNewReleases()
        }
    }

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

        Spacer(modifier = Modifier.height(8.dp))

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
                        navController.navigate("Detalles")
                        detallesViewModel.selectedBook(libro)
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
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),

    ) {
        Row(
            modifier = Modifier.padding(5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Aquí podrías mostrar la imagen del libro usando una librería como Coil
            // AsyncImage(model = libro.volumeInfo.imageLinks?.thumbnail, contentDescription = null)
            AsyncImage(
                // La URL de la imagen. La API a veces devuelve HTTP, así que lo reemplazamos por HTTPS.
                model = libro.volumeInfo.imageLinks?.thumbnail?.replace("http://", "https://"),
                contentDescription = "Portada del libro ${libro.volumeInfo.title}",
                modifier = Modifier
                    // Dale un tamaño fijo a la imagen
                    .size(width = 100.dp, height =100.dp)
                    .clip(RoundedCornerShape(8.dp)),
                // Escala la imagen para que llene el espacio sin deformarse
                contentScale = ContentScale.Crop
            )

            Column() {
                Text(
                    text = libro.volumeInfo.title,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(start = 10.dp),
                )
                libro.volumeInfo.authors?.let { authors ->
                    Text(
                        text = authors.joinToString(", "),
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(start = 10.dp),
                    )
                }
            }
        }
    }
}
