package com.example.bookjournal.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.bookjournal.R
import com.example.bookjournal.books.external.google.BookItem
import com.example.bookjournal.books.external.google.BusquedaViewModel
import com.example.bookjournal.books.external.google.DetallesViewModel
import com.example.bookjournal.books.model.Estatus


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
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.colors(
                // Color del contenedor (fondo) cuando está enfocado
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                // Color del contenedor cuando no está enfocado
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                // Color del texto
                focusedTextColor = MaterialTheme.colorScheme.onSurface,
                unfocusedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                // Color de la línea inferior (indicador) cuando está enfocado
                focusedIndicatorColor = MaterialTheme.colorScheme.primary,
                // Color de la línea inferior cuando no está enfocado
                unfocusedIndicatorColor = MaterialTheme.colorScheme.outline,
                // Color del cursor
                cursorColor = MaterialTheme.colorScheme.primary
            )

        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {

            IconButton(onClick = {}) {
                Icon(
                    painter = painterResource(id = R.drawable.bookmark_24dp_1f1f1f_fill0_wght400_grad0_opsz24_1_),
                    contentDescription = "Leyendo",
                    tint = Color(0xFF723115)
                )
            }

            IconButton(onClick = {}) {
                Icon(
                    painter = painterResource(id = R.drawable.bookmark_24dp_1f1f1f_fill0_wght400_grad0_opsz24_1_),
                    contentDescription = "Pendientes",
                    tint = Color(0xFF723115)
                )
            }

            IconButton(onClick = {}) {
                Icon(
                    painter = painterResource(id = R.drawable.bookmark_24dp_1f1f1f_fill0_wght400_grad0_opsz24_1_),
                    contentDescription = "Leídos",
                    tint = Color(0xFF723115)
                )
            }

            IconButton(onClick = {}) {
                Icon(
                    painter = painterResource(id = R.drawable.bookmark_24dp_1f1f1f_fill0_wght400_grad0_opsz24_1_),
                    contentDescription = "Leídos",
                    tint = Color(0xFF723115)
                )
            }

            IconButton(onClick = {}) {
                Icon(
                    painter = painterResource(id = R.drawable.bookmark_24dp_1f1f1f_fill0_wght400_grad0_opsz24_1_),
                    contentDescription = "Leídos",
                    tint = Color(0xFF723115)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        val noResultsFound = busquedaViewModel.noResultsFound
        val isError = busquedaViewModel.isError
        if (isLoading) {
            // Muestra un indicador de carga mientras se buscan los libros
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }

        }else if (isError) {
            // 2. ERROR DE CONEXIÓN (NUEVO BLOQUE)
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Warning, // Icono de alerta
                    contentDescription = "Error de conexión",
                    tint = MaterialTheme.colorScheme.error, // Color rojo/error
                    modifier = Modifier.size(50.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Error de conexión",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Comprueba tu internet e inténtalo de nuevo.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
    }else if (noResultsFound) {
            // OPCIÓN B: No hay resultados
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null,
                    tint = Color.Gray,
                    modifier = Modifier.size(50.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "No se encontraron libros",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.Gray
                )
            }
        }
        else {
            // Muestra la lista de libros encontrados
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(bookList) { libro ->
                    LibroItem(libro = libro, onClick = {
                        navController.navigate("Detalles")
                        detallesViewModel.selectedBook(
                            detallesViewModel.bookItemToLibro(
                                libro,
                                Estatus.PENDIENTE
                            )
                        )
                        searchText = ""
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
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary,
        )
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
                    .size(width = 100.dp, height = 100.dp)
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
