package com.example.bookjournal.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.absolutePadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.bookjournal.R
import com.example.bookjournal.books.external.google.DetallesViewModel
import com.example.bookjournal.books.external.google.PerfilViewModel
import com.example.bookjournal.books.model.Libro

@Composable
fun PantallaPerfil(
    modifier: Modifier,
    navController: NavHostController,
    perfilViewModel: PerfilViewModel,
    detallesViewModel: DetallesViewModel
) {
    val librosLeyendo = perfilViewModel.leyendoList
    val librosReview = perfilViewModel.reviewsList
    val librosFavorito = perfilViewModel.favoritoList

    LaunchedEffect(Unit) {
        perfilViewModel.inicializarPerfil()
    }

    LazyColumn(
        modifier = modifier.padding(top = 32.dp),
        contentPadding = PaddingValues(bottom = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        //-----------------favoritos-----------------
        item {
            Text(
                text = "Tus Libros Favoritos",
                textAlign = TextAlign.Center,
            )
        }

        if (librosFavorito.isEmpty()) {
            item {
                Text(
                    text = "Aún no has marcado ningún libro como favorito.",
                    modifier = Modifier.padding(16.dp)
                )
            }
        } else {
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 0.1.dp),
                    horizontalArrangement = Arrangement.spacedBy(1.dp)
                ) {
                    // Usamos .take(10) para limitar la lista a los primeros 10 elementos
                    items(librosFavorito.take(10)) { libro ->
                        LibroFavoritoItem(
                            libro = libro,
                            onClick = {
                                navController.navigate("Detalles")
                                detallesViewModel.selectedBook(libro)
                            }
                        )
                    }
                }
            }
        }

        //-----------------Cuenteo-----------------
        item {
            Column(
                modifier = Modifier.padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Libros leidos:",
                )

                Text(
                    text = perfilViewModel.leidosList.size.toString(),
                    style = MaterialTheme.typography.displayLarge,
                    fontWeight = FontWeight.ExtraBold,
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
                    modifier = Modifier.size(width = 150.dp, height = 150.dp),
                    onClick = {navController.navigate("Detalles")
                        detallesViewModel.selectedBook(primerLibro)},
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    )

                ) {
                    AsyncImage(
                        model = primerLibro.cover?.thumbnail?.replace("http://", "https://"),
                        contentDescription = "Portada del libro actualmente leyendo",
                        modifier = Modifier.fillMaxWidth(),
                        contentScale = ContentScale.Crop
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

        item {
            // Comprueba si la lista está vacía para mostrar un mensaje
            if (librosReview.isEmpty()) {
                Text(
                    text = "Aún no has escrito ninguna reseña.",
                    modifier = Modifier.padding(16.dp)
                )
            } else {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp)
                ) {
                    items(librosReview) { libro ->
                        // Llama a un composable reutilizable para mostrar cada libro
                        BookRowItem(libro, {navController.navigate("Reviewhecha")
                            detallesViewModel.selectedBook(libro)})
                    }
                }
            }
        }
    }
}

@Composable
fun BookRowItem(libro: Libro, onClick: () -> Unit) {
    Card(
        modifier = Modifier.size(width = 150.dp, height = 220.dp),
        onClick = onClick,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(Color(0xFFe7d0a7) )
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = libro.cover?.thumbnail?.replace("http://", "https://"),
                contentDescription = "Portada de ${libro.titulo}",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                contentScale = ContentScale.Crop,
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = libro.titulo,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.padding(horizontal = 8.dp),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.Center) {
                (1..5).forEach { index ->
                    val icon = if (index <= (libro.valoracion ?: 0)) {
                        Icons.Filled.Star
                    } else {
                        ImageVector.vectorResource(
                            id = R.drawable.star_rate_24dp_1f1f1f_fill0_wght400_grad0_opsz24)
                    }
                    Icon(
                        imageVector = icon,
                        contentDescription = "Estrella $index",
                        // 4. Dale un color y tamaño
                        tint = Color(0xFF9d9166),
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = libro.resenha.toString(),
                textAlign = TextAlign.Start,
                modifier = Modifier.padding(horizontal = 8.dp),
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )

        }
    }
}
@Composable
fun LibroFavoritoItem(libro: Libro, onClick: () -> Unit) {
    val cardWidth = 45.dp
    val cardHeight = 190.dp

    val lomosDrawables = listOf(
        R.drawable.lomo,
        R.drawable.lomo1,
        R.drawable.lomo2,
        R.drawable.lomo3,
    )

    val randomLomo = rememberSaveable {
        lomosDrawables.random()
    }
    Card(
        modifier = Modifier
            .width(cardWidth)
            .height(cardHeight),
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFAF2E9)),
    ) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center // Centramos todo por defecto
        ) {

            // CAPA 1: La Imagen de fondo
            Image(
                painter = painterResource(id = randomLomo),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
            )

            Text(
                text = libro.titulo,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                color = Color(0xFFFFFFFF),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .rotate(-90f)
                    .requiredWidth(cardHeight) // Obliga a usar el alto como ancho
                    .wrapContentHeight(Alignment.CenterVertically)
            )
        }
    }
}
