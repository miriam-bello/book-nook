package com.example.bookjournal.ui.navegation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.bookjournal.books.external.google.BibliotecaViewModel
import com.example.bookjournal.books.external.google.BusquedaViewModel
import com.example.bookjournal.books.external.google.DetallesViewModel
import com.example.bookjournal.books.external.google.EstadoGlobalViewModel
import com.example.bookjournal.books.external.google.PerfilViewModel
import com.example.bookjournal.ui.screens.PantallaBiblioteca
import com.example.bookjournal.ui.screens.PantallaBusqueda
import com.example.bookjournal.ui.screens.PantallaDetalles
import com.example.bookjournal.ui.screens.PantallaPerfil
import com.example.bookjournal.ui.screens.PantallaReview

@Composable
fun AppNavHost(
    navController: NavHostController,
    busquedaViewModel: BusquedaViewModel,
    detallesViewModel: DetallesViewModel,
    bibliotecaViewModel: BibliotecaViewModel,
    estadoGlobalViewModel: EstadoGlobalViewModel,
    perfilViewModel: PerfilViewModel,
    startDestination: Destination,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController,
        startDestination = startDestination.route
    ) {
        Destination.entries.forEach { destination ->
            composable(destination.route) {
                estadoGlobalViewModel.pantallaActual(destination)
               when (destination) {
                   Destination.BUSQUEDA -> PantallaBusqueda(modifier,navController, busquedaViewModel, detallesViewModel)
                   Destination.BIBLIOTECA -> PantallaBiblioteca(modifier,navController, bibliotecaViewModel, detallesViewModel)
                   Destination.PERFIL -> PantallaPerfil(modifier,navController, perfilViewModel)
                   Destination.DETALLES -> PantallaDetalles(modifier,navController, detallesViewModel)
                   Destination.REVIEW -> PantallaReview(modifier,navController, detallesViewModel)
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
    DETALLES("Detalles", "Detalles", Icons.Default.AccountBox, "Detalles"),
    REVIEW("Review", "Review", Icons.Default.AccountBox, "Review")
}