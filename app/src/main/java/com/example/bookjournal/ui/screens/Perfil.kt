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
import androidx.compose.runtime.LaunchedEffect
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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.bookjournal.books.external.google.PerfilViewModel

@Composable
fun PantallaPerfil(
    modifier: Modifier,
    navController: NavHostController,
    perfilViewModel: PerfilViewModel
) {
    val reviewsList = List(10) { "Review $it" }
    val librosLeyendo = perfilViewModel.leyendoList

    LaunchedEffect(Unit) {
        perfilViewModel.inicializarPerfil()
    }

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
            Column(
                modifier = Modifier.padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Libros leidos:",
                    style = MaterialTheme.typography.headlineLarge
                )

                Text(
                    text = perfilViewModel.leidosList.size.toString(),
                    style = MaterialTheme.typography.displayLarge
                )
            }

        }

        //-----------------leyendo-----------------
        item {
            Text(
                text = "Actualmente leyendo:",
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(8.dp))

            if (librosLeyendo.isNotEmpty()) {

                val primerLibro = librosLeyendo.first()

                Card(
                    modifier = Modifier.size(width = 150.dp, height = 150.dp), // Tamaño fijo
                    onClick = { },
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    )

                ) {
                    AsyncImage(
                        model = primerLibro.cover?.thumbnail?.replace("http://", "https://"),
                        contentDescription = "Portada del libro actualmente leyendo",
                        modifier = Modifier.fillMaxWidth(),
                        contentScale = ContentScale.Crop,

                        )
                    Text(
                        text = primerLibro.titulo,
                        textAlign = TextAlign.Center,
                    )
                }
            } else {
                Text(
                    text = "No estás leyendo ningún libro"
                )
            }
        }


        //-----------------Reviews-----------------
        item {
            Text(
                text = "Reviews",
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // --- Fila Horizontal de Reviews ---
        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                items(reviewsList) { bookTitle ->
                    BookRowItem(bookTitle = bookTitle)
                }
            }
        }
    }
}

@Composable
fun BookRowItem(bookTitle: String) {
    Card(
        modifier = Modifier.size(width = 150.dp, height = 150.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)

    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = "https://covers.openlibrary.org/b/id/8265091-L.jpg", // URL de ejemplo
                contentDescription = "Portada de $bookTitle",
                modifier = Modifier
                    .fillMaxWidth(),
                contentScale = ContentScale.Crop
            )

            Text(
                text = bookTitle,
                textAlign = TextAlign.Center,
            )
        }
    }
}
