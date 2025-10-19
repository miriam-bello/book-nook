package com.example.bookjournal.ui.screens


import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.bookjournal.data.bookList


@Composable
fun PantallaBusqueda(
    navController: NavHostController
) {
    var searchText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 32.dp, start = 16.dp, end = 16.dp)
    )
    {
        TextField(
            value = searchText,
            onValueChange = {
                println("buscando por: $searchText")


            },
            modifier = Modifier
                .fillMaxWidth()
        )


        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp)
        ) {

            IconButton(onClick = {

            }) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Icono",
                )
            }



            IconButton(onClick = {

            }) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Icono",
                )
            }



            IconButton(onClick = {

            }) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Icono",
                )
            }



            IconButton(onClick = {

            }) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Icono",
                )
            }

            IconButton(onClick = {

            }) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Icono",
                )
            }


            IconButton(onClick = {

            }) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Icono",
                )
            }


        }

        LazyColumn {
            items(bookList) { libro ->
                Spacer(modifier = Modifier.height(2.dp))
                IconButton(onClick = { navController.navigate("Detalles")}) {

                }
                Text( libro.titulo)
            }
        }
    }
}

