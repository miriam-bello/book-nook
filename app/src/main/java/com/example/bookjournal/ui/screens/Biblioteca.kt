package com.example.bookjournal.ui.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage

@Composable
fun PantallaBiblioteca(
    modifier: Modifier,
    navController: NavHostController
) {
    var searchText by remember { mutableStateOf("") }
    // Listas de ejemplo para cada categoría
    val librosList = List(21) { "Leído $it" }

    // LazyVerticalGrid para mostrar los libros en una cuadrícula
    LazyVerticalGrid(
        columns = GridCells.Fixed(3), // 3 columnas
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 32.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp), // Espacio vertical entre celdas
        horizontalArrangement = Arrangement.spacedBy(8.dp) // Espacio horizontal entre celdas
    ) {
        // El buscador ocupa las 3 columnas
        item(span = { GridItemSpan(maxLineSpan) }) {
            TextField(
                value = searchText,
                onValueChange = { searchText = it },
                label = { Text("Buscar libros en tu biblioteca...") },
                modifier = Modifier.fillMaxWidth()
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
                Icon(imageVector = Icons.Default.Check, contentDescription = "Leídos")
                Icon(imageVector = Icons.Default.Check, contentDescription = "Pendientes")
                Icon(imageVector = Icons.Default.Check, contentDescription = "Leyendo")
            }
        }

        // Aquí empieza la lista de libros en la cuadrícula
        items(librosList) { bookTitle ->
            BookItem(bookTitle = bookTitle)
        }
    }
}

// Composable reutilizable para cada libro, adaptado para la cuadrícula
@Composable
fun BookItem(bookTitle: String) {
    Card {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = "https://covers.openlibrary.org/b/id/8265091-L.jpg", // URL de ejemplo
                contentDescription = "Portada de $bookTitle",
                modifier = Modifier
                    .size(width = 150.dp, height = 150.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = bookTitle,
                style = MaterialTheme.typography.bodySmall, // Texto más pequeño
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
