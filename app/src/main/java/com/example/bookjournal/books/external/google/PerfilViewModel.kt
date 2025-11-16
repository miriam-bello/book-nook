package com.example.bookjournal.books.external.google

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookjournal.books.model.Estatus
import com.example.bookjournal.books.model.Libro
import com.example.bookjournal.books.persistencia.LibroRepositorio
import kotlinx.coroutines.launch

class PerfilViewModel(val libroRepositorio: LibroRepositorio) : ViewModel() {
    var leyendoList: List<Libro> by mutableStateOf(emptyList())
        private set
    var leidosList: List<Libro> by mutableStateOf(emptyList())
        private set
    var reviewsList: List<Libro> by mutableStateOf(emptyList())
        private set
    var favoritoList: List<Libro> by mutableStateOf(emptyList())
        private set

    fun inicializarPerfil() {
        viewModelScope.launch {
            libroRepositorio.getLibros().collect { listaCompletaDeLibros ->
                leyendoList = listaCompletaDeLibros.filter { it.estatus.equals(Estatus.LEYENDO) }
                leidosList = listaCompletaDeLibros.filter { it.estatus == Estatus.LEIDO }
                reviewsList = listaCompletaDeLibros.filter { it.valoracion != null }
                favoritoList = listaCompletaDeLibros.filter { it.esFavorito == true }
            }
        }
    }
}