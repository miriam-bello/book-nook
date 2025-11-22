package com.example.bookjournal.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.bookjournal.R
import com.example.bookjournal.books.external.google.BibliotecaViewModel
import com.example.bookjournal.books.external.google.DetallesViewModel
import com.example.bookjournal.books.model.Libro
import com.example.bookjournal.books.persistencia.LibroRepositorio

@Composable
fun PantallaBiblioteca(
    modifier: Modifier,
    navController: NavHostController,
    bibliotecaViewModel: BibliotecaViewModel,
    detallesViewModel: DetallesViewModel
) {
    // Inicializar la biblioteca
    LaunchedEffect(Unit) {
        bibliotecaViewModel.inicializarBiblioteca()
    }

    var searchText by remember { mutableStateOf("") }
    var listaMostrada by remember { mutableStateOf("todos") }
    val librosList by remember {bibliotecaViewModel.librosAmostrar}


    // LazyVerticalGrid para mostrar los libros en una cuadrícula
    LazyVerticalGrid(
        columns = GridCells.Fixed(3), // 3 columnas
        modifier = modifier // Usar el modifier pasado por parámetro
            .fillMaxSize()
            .padding(top = 32.dp),
        // Agregamos padding inferior (bottom) para que no se corte con la barra de navegación
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp), // Espacio vertical entre celdas
        horizontalArrangement = Arrangement.spacedBy(8.dp) // Espacio horizontal entre celdas
    ) {
        // El buscador ocupa las 3 columnas
        item(span = { GridItemSpan(maxLineSpan) }) {
            TextField(
                value = searchText,
                onValueChange = { searchText = it
                                bibliotecaViewModel.filtrar(listaMostrada, searchText)},
                label = { Text("Buscar libros en tu biblioteca...") },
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
        }

        // La fila de iconos también ocupa las 3 columnas
        item(span = { GridItemSpan(maxLineSpan) }) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {

                //Boton libros todos
                IconButton(
                    onClick = {
                        listaMostrada = "todos"
                        bibliotecaViewModel.filtrar(listaMostrada, searchText)
                    },
                    modifier = Modifier.background(
                        if (listaMostrada == "todos") Color(0xFF723115).copy(alpha = 0.2f) else Color.Transparent,
                        shape = CircleShape
                    )
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.all_inclusive_24dp_1f1f1f_fill0_wght400_grad0_opsz24),
                        contentDescription = "todos",
                        tint = Color(0xFF723115)

                    )
                }

                //Boton libros leyendo
                IconButton(
                    onClick = {
                        listaMostrada = "Leyendo"
                        bibliotecaViewModel.filtrar(listaMostrada, searchText)
                    },
                    modifier = Modifier.background(
                        if (listaMostrada == "Leyendo") Color(0xFF723115).copy(alpha = 0.2f) else Color.Transparent,
                        shape = CircleShape
                    )
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.book_ribbon_24dp_1f1f1f_fill0_wght400_grad0_opsz24),
                        contentDescription = "Leyendo",
                        tint = Color(0xFF723115)

                    )
                }

                //Boton libros pendientes
                IconButton(
                    onClick = {
                        listaMostrada = "Pendientes"
                        bibliotecaViewModel.filtrar(listaMostrada, searchText)
                    },
                    modifier = Modifier.background(
                        if (listaMostrada == "Pendientes") Color(0xFF723115).copy(alpha = 0.2f) else Color.Transparent,
                        shape = CircleShape
                    )
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.book_pendientes),
                        contentDescription = "Pendientes",
                        tint = Color(0xFF723115)
                    )
                }

                //Boton libros leidos
                IconButton(
                    onClick = {
                        listaMostrada = "Leidos"
                        bibliotecaViewModel.filtrar(listaMostrada, searchText)
                    },
                    modifier = Modifier.background(
                        if (listaMostrada == "Leidos") Color(0xFF723115).copy(alpha = 0.2f) else Color.Transparent,
                        shape = CircleShape
                    )
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.book_leidos),
                        contentDescription = "Leídos",
                        tint = Color(0xFF723115)

                    )
                }

                //Boton libros favoritos
                IconButton(
                    onClick = {
                        listaMostrada = "Favoritos"
                        bibliotecaViewModel.filtrar(listaMostrada, searchText)
                    },
                    modifier = Modifier.background(
                        if (listaMostrada == "Favoritos") Color(0xFF723115).copy(alpha = 0.2f) else Color.Transparent,
                        shape = CircleShape
                    )
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.star_shine_24dp_1f1f1f_fill0_wght400_grad0_opsz24),
                        contentDescription = "Favoritos",
                        tint = Color(0xFF723115)

                    )
                }
            }
        }

        // Aquí empieza la lista de libros en la cuadrícula
        items(librosList) { libro ->
            BookItem(libro = libro, onClick = {
                navController.navigate("Detalles")
                detallesViewModel.selectedBook(libro)
            })
        }
    }
}

// Composable reutilizable para cada libro, adaptado para la cuadrícula
@Composable
fun BookItem(libro: Libro, onClick: () -> Unit) {
    Card(
        modifier = Modifier.clickable(onClick = onClick), colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        )
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,

            ) {
            AsyncImage(
                model = libro.cover?.smallThumbnail?.replace("http://", "https://"),
                contentDescription = "Portada de ${libro.titulo}",
                modifier = Modifier
                    .size(width = 150.dp, height = 150.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = libro.titulo,
                style = MaterialTheme.typography.bodySmall,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
