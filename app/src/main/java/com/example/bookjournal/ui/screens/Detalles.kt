package com.example.bookjournal.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.bookjournal.books.external.google.DetallesViewModel

@Composable
fun PantallaDetalles(
    modifier: Modifier,
    navController: NavHostController,
    detallesViewModel: DetallesViewModel
) {
    val bookInfo = detallesViewModel.libro?.volumeInfo
    Column (modifier = modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState()) // Permite el scroll vertical
        .padding(),
        horizontalAlignment = Alignment.CenterHorizontally )
    {
        // Portada del libro
        AsyncImage(
            model = bookInfo?.imageLinks?.thumbnail?.replace("http://", "https://"),
            contentDescription = "Portada de ${bookInfo?.title}",
            modifier = Modifier
                .height(250.dp) // Hacemos la imagen más grande
                .clip(MaterialTheme.shapes.medium),
            contentScale = ContentScale.Fit
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Título
        Text(
            text = bookInfo?.title ?: "Sin titulo",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        // Autores
        if (!bookInfo?.authors.isNullOrEmpty()) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "por ${bookInfo.authors.joinToString(", ")}",
                style = MaterialTheme.typography.titleMedium,
                fontStyle = FontStyle.Italic
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Descripción
        if (!bookInfo?.description.isNullOrBlank()) {
            Text(
                text = bookInfo.description,
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(modifier = Modifier.height(24.dp))
        }


    }
}

