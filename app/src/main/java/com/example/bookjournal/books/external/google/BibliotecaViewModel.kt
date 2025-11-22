package com.example.bookjournal.books.external.google

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.toLowerCase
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

    var todosList: List<Libro> by mutableStateOf(emptyList())
        private set

    var librosAmostrar = mutableStateOf(emptyList<Libro>())


    fun filtrar(listaMostrada : String, filtro : String) {
        var lista =  when (listaMostrada) {
            "Leidos" -> leidosList
            "Pendientes" -> pendientesList
            "Favoritos" -> favoritoList
            "Leyendo"-> leyendoList
            else -> todosList
        }
        librosAmostrar.value = lista.filter { it.titulo.toLowerCase().contains(filtro.toLowerCase()) }

    }

    fun inicializarBiblioteca() {
        viewModelScope.launch {
            libroRepositorio.getLibros().collect { listaCompletaDeLibros ->
                // Filtramos la lista completa cada vez que hay una actualización
                leidosList = listaCompletaDeLibros.filter {it.estatus.equals(Estatus.LEIDO) }
                pendientesList = listaCompletaDeLibros.filter { it.estatus.equals(Estatus.PENDIENTE) }
                leyendoList = listaCompletaDeLibros.filter { it.estatus.equals(Estatus.LEYENDO) }
                favoritoList = listaCompletaDeLibros.filter { it.esFavorito == true }
                todosList = listaCompletaDeLibros
                filtrar("todos", "")
            }
        }
    }

}