package com.example.bookjournal.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.bookjournal.R
import com.example.bookjournal.books.external.google.DetallesViewModel
import com.example.bookjournal.books.external.google.PerfilViewModel

@Composable
fun PantallaReviewHecha(
    modifier: Modifier,
    navController: NavHostController,
    detallesViewModel: DetallesViewModel,
    perfilViewModel: PerfilViewModel,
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
        //cabecera con titulo, imagen, autor y genero
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top // Alineamos los elementos al tope del Row
        ) {
            // Portada del libro
            AsyncImage(
                model = bookInfo?.cover?.thumbnail?.replace("http://", "https://"),
                contentDescription = "Portada de libro",
                modifier = Modifier
                    .size(width = 150.dp, height = 150.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(20.dp))

            Column() {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Título
                    Text(
                        text = bookInfo?.titulo ?: "Sin titulo",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )

                    //Recomendado
                    if (bookInfo?.esRecomendado == true) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = ImageVector.vectorResource(id = R.drawable.thumb_up_24dp_1f1f1f_fill0_wght400_grad0_opsz24),
                            contentDescription = "Recomendado",
                            tint = Color(0xFF9d9166),
                            modifier = Modifier.size(60.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))

                // Autor
                if (!bookInfo?.genero.isNullOrEmpty()) {
                    Text(
                        // Une la lista de géneros en un solo String, separado por comas
                        text = bookInfo?.autor?.joinToString(", ") ?: "Sin género",
                    )
                }

                //Genero
                if (!bookInfo?.genero.isNullOrEmpty()) {
                    Text(
                        // Une la lista de géneros en un solo String, separado por comas
                        text = bookInfo?.genero?.joinToString(", ") ?: "Sin género",
                    )
                }


            }

        }

        //Puntuación, spicy, reseña y add a fav
        Spacer(modifier = Modifier.height(20.dp))

        //puntuacion
        Text(
            text = "Puntuación:"
        )
        Row(horizontalArrangement = Arrangement.Center) {
            (1..5).forEach { index ->
                val icon = if (index <= (bookInfo?.valoracion ?: 0)) {
                    Icons.Filled.Star
                } else {
                    ImageVector.vectorResource(id = R.drawable.star_rate_24dp_1f1f1f_fill0_wght400_grad0_opsz24)
                }
                Icon(
                    imageVector = icon,
                    contentDescription = "Puntuacion $index",
                    // 4. Dale un color y tamaño
                    tint = Color(0xFF723115),
                    modifier = Modifier.size(60.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        //Spicy
        Text(
            text = "Spicy:"
        )
        Row(horizontalArrangement = Arrangement.Center) {
            (1..5).forEach { index ->
                val icon = if (index <= (bookInfo?.spicy ?: 0)) {
                    ImageVector.vectorResource(id = R.drawable.spicy_relleno)
                } else {
                    ImageVector.vectorResource(id = R.drawable.spicy_borde)
                }
                Icon(
                    imageVector = icon,
                    contentDescription = "Puntuacion $index",
                    // 4. Dale un color y tamaño
                    tint = Color(0xFF723115),
                    modifier = Modifier.size(60.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        //Mostrar reseña
        if (!bookInfo?.resenha.isNullOrEmpty()) {
            Text(
                text = "Reseña:",
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Start)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFe7d0a7))
                    .padding(20.dp)
            ) {
                Text(
                    text = bookInfo?.resenha ?: "",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }


    }
}
