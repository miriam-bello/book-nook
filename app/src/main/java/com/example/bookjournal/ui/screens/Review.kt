package com.example.bookjournal.ui.screens

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.example.bookjournal.R
import com.example.bookjournal.books.external.google.DetallesViewModel
import com.example.bookjournal.ui.theme.BookJournalTheme

@Composable
fun PantallaReview(
    modifier: Modifier,
    navController: NavHostController,
    detallesViewModel: DetallesViewModel
) {
    val bookInfo = detallesViewModel.libro
    val rating by detallesViewModel.rating.collectAsState()
    val reviewText by detallesViewModel.reviewText.collectAsState()
    val spicyRating by detallesViewModel.spicyRating.collectAsState()
    val isRecomendado by detallesViewModel.isRecomendado.collectAsState()
    val isFavorite by detallesViewModel.isFavorite.collectAsState()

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
                    .size(width = 100.dp, height = 100.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(20.dp))

            Column(modifier = Modifier.weight(1f)) {
                // Título
                Text(
                    text = bookInfo?.titulo ?: "Sin titulo",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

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
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {

            for (index in 1..5) {
                IconButton(onClick = { detallesViewModel.setRating(index) }) {
                    Icon(
                        imageVector = (if (index <= rating) Icons.Filled.Star else ImageVector.vectorResource(
                            id = R.drawable.star_rate_24dp_1f1f1f_fill0_wght400_grad0_opsz24
                        )),
                        contentDescription = "Estrella $index",
                        tint = if (index <= rating) Color(0xFF9d9166) else Color(
                            0xFF9d9166
                        ),
                        modifier = Modifier.size(40.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        //spicy
        Text(
            text = "Spicy:"
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            (1..5).forEach { index ->
                IconButton(onClick = { detallesViewModel.setSpicyRating(index)}) {
                    Icon(
                        imageVector = (if (index <= spicyRating) ImageVector.vectorResource(id = R.drawable.spicy_relleno) else ImageVector.vectorResource(
                            id = R.drawable.spicy_borde
                        )),
                        contentDescription = "Spicy $index",
                        tint = if (index <= spicyRating) Color(0xFF723115) else Color(0xFF723115),
                        modifier = Modifier.size(40.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        //escribir reseña
        OutlinedTextField(
            value = reviewText,
            onValueChange = { detallesViewModel.setReviewText(it) },
            label = { Text("Escribe tu reseña...") },
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp),
            singleLine = false,
            colors = androidx.compose.material3.TextFieldDefaults.colors(
                focusedContainerColor = Color(0xFFe7d0a7),
                unfocusedContainerColor = Color(0xFFe7d0a7)
            )
        )

        Spacer(modifier = Modifier.height(15.dp))

        //Marcar como recomendado
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Marcar como recomendado"
            )
            Switch(
                checked = isRecomendado,
                onCheckedChange = { detallesViewModel.setIsRecommended(it) },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color(0xFF723115),
                )
            )
        }

        //Marcar como favorito
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Marcar como favorito"
            )
            Switch(
                checked = isFavorite,
                onCheckedChange = { detallesViewModel.setIsFavorite(it) },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color(0xFF723115),
                )
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Botón de Guardar
        Button(
            onClick = {
                detallesViewModel.guardarReview(
                    puntuacionEstrellas = rating,
                    puntuacionSpicy = spicyRating,
                    textoReseña = reviewText,
                    esFavorito = isFavorite,
                    esRecomendado = isRecomendado
                )
                navController.popBackStack()

            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                //  El color del fondo del botón
                containerColor = Color(0xFF723115),
                //El color del texto
                contentColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Guardar Reseña")
        }
    }
}
