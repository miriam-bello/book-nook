package com.example.bookjournal.books.external.google

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookjournal.books.model.Estatus
import com.example.bookjournal.books.model.Libro
import com.example.bookjournal.books.persistencia.LibroRepositorio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetallesViewModel(val libroRepository: LibroRepositorio) : ViewModel() {
    var libro: Libro? = null;
    private var _addingBook = MutableStateFlow(false);
    val addingBook = _addingBook.asStateFlow()

    fun addingBook(addingBook: Boolean) {
        this._addingBook.value = addingBook
    }

    fun selectedBook(libroItem: Libro) {
        libro = libroItem
    }

    fun bookItemToLibro(bookItem: BookItem, estado: Estatus): Libro {
        return Libro(
            googleId = bookItem.id,
            titulo = bookItem.volumeInfo.title,
            autor = bookItem.volumeInfo.authors,
            sinopsis = bookItem.volumeInfo.description,
            editorial = bookItem.volumeInfo.publisher,
            genero = bookItem.volumeInfo.categories,
            paginas = bookItem.volumeInfo.pageCount,
            fechaPublicacion = bookItem.volumeInfo.publishedDate,
            valoracion = null,
            cover = bookItem.volumeInfo.imageLinks,
            idioma = bookItem.volumeInfo.language,
            spicy = null,
            resenha = null,
            esFavorito = null,
            esRecomendado = null,
            estatus = estado
        )
    }

    fun marcarLeyendo() {
        viewModelScope.launch {
            libroRepository.insertLibro(libro!!.copy(estatus = Estatus.LEYENDO))
        }
    }

    fun marcarLeido() {
        viewModelScope.launch {
            libroRepository.insertLibro(libro!!.copy(estatus = Estatus.LEIDO))
        }
    }

    fun marcarPendiente() {
        viewModelScope.launch {
            libroRepository.insertLibro(libro!!.copy(estatus = Estatus.PENDIENTE))
        }
    }

    fun borrarLibro() {
        viewModelScope.launch {
            libroRepository.deleteLibro(libro!!)
        }
    }

    fun guardarReview(
        puntuacionEstrellas: Int,
        puntuacionSpicy: Int,
        textoReseña: String,
        esFavorito: Boolean,
        esRecomendado: Boolean
    ) {
        if (libro == null) {
            println("Error: No se puede guardar la reseña, el libro es nulo.")
            return
        }

        val libroActualizado = libro!!.copy(
            valoracion = puntuacionEstrellas,
            spicy = puntuacionSpicy,
            resenha = textoReseña,
            esFavorito = esFavorito,
            esRecomendado = esRecomendado,
            //Si guardar una reseña implica que el libro ya está "Leído"
            estatus = Estatus.LEIDO
        )

        viewModelScope.launch {
            libroRepository.insertLibro(libroActualizado)
        }

    }


}