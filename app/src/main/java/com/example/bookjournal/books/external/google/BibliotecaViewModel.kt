package com.example.bookjournal.books.external.google

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookjournal.books.model.Estatus
import com.example.bookjournal.books.model.Libro
import com.example.bookjournal.books.persistencia.LibroRepositorio
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch

class BibliotecaViewModel(val libroRepositorio: LibroRepositorio) : ViewModel() {
    var leidosList: List<Libro> by mutableStateOf(emptyList())
        private set

    var pendientesList: List<Libro> by mutableStateOf(emptyList())
        private set

    var leyendoList: List<Libro> by mutableStateOf(emptyList())
        private set

    var favoritoList: List<Libro> by mutableStateOf(emptyList())
        private set

    fun inicializarBiblioteca() {
        viewModelScope.launch {
            libroRepositorio.getLibros().collect { listaCompletaDeLibros ->
                // Filtramos la lista completa cada vez que hay una actualización
                leidosList = listaCompletaDeLibros.filter {it.estatus.equals(Estatus.LEIDO) }
                pendientesList = listaCompletaDeLibros.filter { it.estatus.equals(Estatus.PENDIENTE) }
                leyendoList = listaCompletaDeLibros.filter { it.estatus.equals(Estatus.LEYENDO) }
                favoritoList = listaCompletaDeLibros.filter { it.esFavorito == true }
            }
        }
    }

}