package com.example.bookjournal.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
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
    detallesViewModel: DetallesViewModel
) {
    var searchText by remember { mutableStateOf("") }
    var activeCategory by remember { mutableStateOf("") }

    val lastClickTimeRef = remember { mutableLongStateOf(0L) }
    val debounceTime = 500L // Medio segundo

// Envolvemos la lógica en una lambda recordada
    val onCategoryClick = remember {
        { query: String, categoryName: String ->
            val currentTime = System.currentTimeMillis()

            // Leemos el valor actual del Ref
            val lastTime = lastClickTimeRef.longValue

            // Si ha pasado suficiente tiempo...
            if (currentTime - lastTime > debounceTime) {
                // Actualizamos el tiempo INMEDIATAMENTE
                lastClickTimeRef.longValue = currentTime

                // Ejecutamos la lógica
                activeCategory = categoryName
                busquedaViewModel.buscarEnGoogle(query)
            }
        }
    }
    // Estado para el LazyColumn
    val listState = rememberLazyListState()

    val bookList = busquedaViewModel.bookList
    val isLoading = busquedaViewModel.isLoading

    LaunchedEffect(Unit) {
        if (bookList.isEmpty()) {
            // Llama a la nueva función del ViewModel para obtener novedades "destacadas"
            busquedaViewModel.loadNewReleases()
        }
    }
    
    // Detectar final del scroll para cargar más
    // Se llama cada vez que cambie el layout o el scroll
    val reachedBottom: Boolean by remember {
        derivedStateOf {
            val lastVisibleItem = listState.layoutInfo.visibleItemsInfo.lastOrNull()
            // Si el último item visible es el último de la lista total
            lastVisibleItem?.index != 0 && lastVisibleItem?.index == listState.layoutInfo.totalItemsCount - 1
        }
    }

    // Efecto para cargar más cuando llegamos al fondo
    LaunchedEffect(reachedBottom) {
        if (reachedBottom) {
            busquedaViewModel.loadNextItems()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 32.dp, start = 16.dp, end = 16.dp)
    ) {
        TextField(
            value = searchText,
            onValueChange = {
                searchText = it
                activeCategory = "" // Resetea la categoría visual al escribir
                // Llama al ViewModel para buscar
                busquedaViewModel.buscarEnGoogle(searchText)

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

            //Filtro fantasia
            IconButton(
                onClick = {
                    onCategoryClick("subject:fantasy", "fantasy")
                },
                modifier = Modifier.background(
                    if (activeCategory == "fantasy") Color(0xFF723115).copy(alpha = 0.2f) else Color.Transparent,
                    shape = CircleShape
                )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.swords_24dp_1f1f1f_fill0_wght400_grad0_opsz24),
                    contentDescription = "Fantasía",
                    tint = Color(0xFF723115)
                )
            }

            //Filtro romance
            IconButton(
                onClick = {
                    onCategoryClick("subject:romance", "romance")
                },
                modifier = Modifier.background(
                    if (activeCategory == "romance") Color(0xFF723115).copy(alpha = 0.2f) else Color.Transparent,
                    shape = CircleShape
                )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.partner_heart_24dp_1f1f1f_fill0_wght400_grad0_opsz24),
                    contentDescription = "Romance",
                    tint = Color(0xFF723115)
                )
            }

            //Filtro misterio
            IconButton(
                onClick = {
                    onCategoryClick("subject:mystery", "mystery")
                },
                modifier = Modifier.background(
                    if (activeCategory == "mystery") Color(0xFF723115).copy(alpha = 0.2f) else Color.Transparent,
                    shape = CircleShape
                )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.mystery_24dp_1f1f1f_fill0_wght400_grad0_opsz24),
                    contentDescription = "Misterio",
                    tint = Color(0xFF723115)
                )
            }

            //Filtro ciencia ficcion
            IconButton(
                onClick = {
                    onCategoryClick("subject:science fiction", "scifi")
                },
                modifier = Modifier.background(
                    if (activeCategory == "scifi") Color(0xFF723115).copy(alpha = 0.2f) else Color.Transparent,
                    shape = CircleShape
                )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.science_24dp_1f1f1f_fill0_wght400_grad0_opsz24),
                    contentDescription = "Ciencia Ficción",
                    tint = Color(0xFF723115)
                )
            }

            //terror
            IconButton(
                onClick = {
                    onCategoryClick("subject:horror", "horror")
                },
                modifier = Modifier.background(
                    if (activeCategory == "horror") Color(0xFF723115).copy(alpha = 0.2f) else Color.Transparent,
                    shape = CircleShape
                )
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.skull_24dp_1f1f1f_fill0_wght400_grad0_opsz24),
                    contentDescription = "Terror",
                    tint = Color(0xFF723115)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        val noResultsFound = busquedaViewModel.noResultsFound
        val isError = busquedaViewModel.isError
        
        // Manejo de estados principales
        if (isError && bookList.isEmpty()) {
             // Error y no tenemos nada que mostrar
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Warning, 
                    contentDescription = "Error de conexión",
                    tint = MaterialTheme.colorScheme.error,
                    modifier = Modifier.size(50.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text("Error de conexión")
            }
        } else if (noResultsFound) {
             // Sin resultados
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
                Text("No se encontraron libros", color = Color.Gray)
            }
        } else {
            // Lista de libros con carga infinita
            LazyColumn(
                state = listState, // Asignamos el estado
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 100.dp)
            ) {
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
                
                // Item de carga al final de la lista
                if (isLoading) {
                    item {
                         Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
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
