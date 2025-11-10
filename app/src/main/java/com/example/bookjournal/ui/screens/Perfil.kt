package com.example.bookjournal.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
fun PantallaPerfil(
    modifier: Modifier,
    navController: NavHostController
) {
    val proximasList = List(5) { "Próxima Lectura $it" }

    LazyColumn(
        modifier = modifier.padding(top = 32.dp),
        contentPadding = PaddingValues(bottom = 16.dp), // Padding en la parte inferior
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        //-----------------favoritos-----------------
        item {
            Text(
                text = "Favoritos",
                textAlign = TextAlign.Center,
            )
            // Aquí iría una LazyRow con los libros favoritos
        }


        //-----------------Cuenteo-----------------
        item {
            Column(modifier = Modifier.padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Libros leidos:",
                    style = MaterialTheme.typography.headlineLarge
                )

                Text(
                    text = "0", //cambiar por variable
                    style = MaterialTheme.typography.displayLarge
                )
            }

        }

        //-----------------leyendo-----------------
        item {
            Text(
                text = "Actualmente leyendo",
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Card(
                modifier = Modifier.size(width = 150.dp, height = 150.dp), // Tamaño fijo
                onClick = { },
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            ) {
                AsyncImage(
                    model = "https://covers.openlibrary.org/b/id/8265091-L.jpg", // URL de ejemplo
                    contentDescription = "Portada del libro actualmente leyendo",
                    modifier = Modifier.fillMaxWidth(), // Rellena la tarjeta
                    contentScale = ContentScale.Crop,
                )
            }
        }

        //-----------------TBR-----------------
        item {
            Text(
                text = "Próximas lecturas",
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // --- Fila Horizontal de Próximas Lecturas ---
        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                items(proximasList) { bookTitle ->
                    BookRowItem(bookTitle = bookTitle)
                }
            }
        }
    }
}

@Composable
fun BookRowItem(bookTitle: String) {
    Card(
        modifier = Modifier.size(width = 150.dp, height = 150.dp), // Tamaño fijo
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)

    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = "https://covers.openlibrary.org/b/id/8265091-L.jpg", // URL de ejemplo
                contentDescription = "Portada de $bookTitle",
                modifier = Modifier

                    .fillMaxWidth()
                    .clip(RoundedCornerShape(4.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(8.dp)) // Spacer vertical
            Text(
                text = bookTitle,
                textAlign = TextAlign.Center, // Texto centrado
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
