package com.example.bookjournal.ui.navegation

import android.content.res.Resources
import android.graphics.drawable.Drawable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.bookjournal.R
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
import com.example.bookjournal.ui.screens.PantallaReviewHecha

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
                   Destination.PERFIL -> PantallaPerfil(modifier,navController, perfilViewModel, detallesViewModel)
                   Destination.DETALLES -> PantallaDetalles(modifier,navController, detallesViewModel)
                   Destination.REVIEW -> PantallaReview(modifier,navController, detallesViewModel)
                   Destination.REVIEWHECHA -> PantallaReviewHecha(modifier,navController, detallesViewModel,perfilViewModel)
               }
            }
        }
    }

    }
enum class Destination(
    val route: String,
    val label: String,
    val icon: Int,
    val contentDescription: String
) {
    BUSQUEDA("Busqueda", "Busqueda", icon = R.drawable.search_24dp_1f1f1f_fill0_wght400_grad0_opsz24, "Busqueda"),
    BIBLIOTECA("Biblioteca", "Biblioteca", icon = R.drawable.book_4_24dp_1f1f1f_fill0_wght400_grad0_opsz24, "Biblioteca"),
    PERFIL("Perfil", "Perfil", icon = R.drawable.account_circle_24dp_1f1f1f_fill0_wght400_grad0_opsz24, "Perfil"),
    DETALLES("Detalles", "Detalles", icon = R.drawable.coffee_24dp_1f1f1f_fill0_wght400_grad0_opsz24, "Detalles"),
    REVIEW("Review", "Review", R.drawable.coffee_24dp_1f1f1f_fill0_wght400_grad0_opsz24, "Review"),
    REVIEWHECHA("Reviewhecha", "Reviewhecha", R.drawable.coffee_24dp_1f1f1f_fill0_wght400_grad0_opsz24, "Review"),
}