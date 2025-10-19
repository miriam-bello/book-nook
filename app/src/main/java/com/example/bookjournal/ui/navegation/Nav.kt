package com.example.bookjournal.ui.navegation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.bookjournal.ui.screens.PantallaBiblioteca
import com.example.bookjournal.ui.screens.PantallaBusqueda
import com.example.bookjournal.ui.screens.PantallaDetalles
import com.example.bookjournal.ui.screens.PantallaPerfil

@Composable
fun AppNavHost(
    navController: NavHostController,
    startDestination: Destination,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController,
        startDestination = startDestination.route
    ) {
        Destination.entries.forEach { destination ->
            composable(destination.route) {
               when (destination) {
                   Destination.BUSQUEDA -> PantallaBusqueda(navController)
                   Destination.BIBLIOTECA -> PantallaBiblioteca(navController)
                   Destination.PERFIL -> PantallaPerfil(navController)
                   Destination.DETALLES -> PantallaDetalles(navController)

               }
            }
        }
    }


    }
enum class Destination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val contentDescription: String
) {
    BUSQUEDA("Busqueda", "Busqueda", Icons.Default.Home, "Busqueda"),
    BIBLIOTECA("Biblioteca", "Biblioteca", Icons.Default.Favorite, "Biblioteca"),
    PERFIL("Perfil", "Perfil", Icons.Default.AccountBox, "Perfil"),
    DETALLES("Detalles", "Detalles", Icons.Default.AccountBox, "Detalles")

}