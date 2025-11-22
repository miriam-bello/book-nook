package com.example.bookjournal.books.external.google

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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

    //puntuacion
    var _rating = MutableStateFlow(0)
    val rating = _rating.asStateFlow()

    //texto review
    val _reviewText = MutableStateFlow("")
    val reviewText = _reviewText.asStateFlow()

    //puntuacion spicy
    val _spicyRating = MutableStateFlow(0)
    val spicyRating = _spicyRating.asStateFlow()

    //es favorito
    val _isFavorite = MutableStateFlow(false)
    val isFavorite = _isFavorite.asStateFlow()

    // es recomendado
    val _isRecomendado = MutableStateFlow(false)
    val isRecomendado = _isRecomendado.asStateFlow()


    fun addingBook(addingBook: Boolean) {
        this._addingBook.value = addingBook
    }

    fun selectedBook(libroItem: Libro) {
        libro = libroItem
        _rating.value = libroItem.valoracion ?: 0
        _reviewText.value = libroItem.resenha ?: ""
        _spicyRating.value = libroItem.spicy ?: 0
        _isRecomendado.value = libroItem.esRecomendado ?: false
        _isFavorite.value = libroItem.esFavorito ?: false
    }

    fun estaEnBiblioteca(): Boolean {
        return libro?.id != null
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

    fun setRating(rating: Int) {
        _rating.value = rating
    }

    fun setReviewText(reviewText: String) {
        _reviewText.value = reviewText
    }

    fun setSpicyRating(spicyRating: Int) {
        _spicyRating.value = spicyRating
    }

    fun setIsFavorite(isFavorite: Boolean) {
        _isFavorite.value = isFavorite
    }

    fun setIsRecommended(isRecommended: Boolean) {
        _isRecomendado.value = isRecommended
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