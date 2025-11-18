package com.example.bookjournal.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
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
    val bookInfo = detallesViewModel.libro
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()) // Permite el scroll vertical
            .padding(25.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top // Alineamos los elementos al tope del Row
        ) {
            // Portada del libro
            AsyncImage(
                model = bookInfo?.cover?.thumbnail?.replace("http://", "https://"),
                contentDescription = "Portada de ${bookInfo?.titulo}",
                modifier = Modifier
                    .size(width = 100.dp, height = 100.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(25.dp))
            Column(modifier = Modifier.weight(1f)) {
                // Título
                Text(
                    text = bookInfo?.titulo ?: "Sin titulo",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF452e1d)
                )

                // Autores
                if (!bookInfo?.autor.isNullOrEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "por ${bookInfo.autor.joinToString(", ")}",
                        style = MaterialTheme.typography.titleMedium,
                        fontStyle = FontStyle.Italic
                    )
                }

                // Editorial
                if (!bookInfo?.autor.isNullOrEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Editorial: ${bookInfo.editorial}",
                        style = MaterialTheme.typography.titleMedium,
                        fontStyle = FontStyle.Italic
                    )
                }

                // fechaPublicacion
                if (!bookInfo?.autor.isNullOrEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Fecha publicación ${bookInfo.fechaPublicacion}",
                        style = MaterialTheme.typography.titleMedium,
                        fontStyle = FontStyle.Italic
                    )
                }

                // Páginas
                if (!bookInfo?.autor.isNullOrEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Páginas ${bookInfo.paginas}",
                        style = MaterialTheme.typography.titleMedium,
                        fontStyle = FontStyle.Italic
                    )
                }

                // idioma
                if (!bookInfo?.autor.isNullOrEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Idioma ${bookInfo.idioma}",
                        style = MaterialTheme.typography.titleMedium,
                        fontStyle = FontStyle.Italic
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        // Descripción
        if (!bookInfo?.sinopsis.isNullOrBlank()) {
            Text(
                text = bookInfo.sinopsis,
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(modifier = Modifier.height(24.dp))
        }


    }
}
