package com.example.bookjournal.books.external.google

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class BusquedaViewModel : ViewModel() {
    var bookList: List<BookItem> by mutableStateOf(emptyList())
        private set

    var isLoading: Boolean by mutableStateOf(false)
        private set

    private val _searchText = MutableStateFlow("")
    val searchText = _searchText.asStateFlow()

    init {
        // Escuchamos los cambios en el texto de búsqueda
        _searchText
            // Espera 500ms después de la última letra escrita
            .debounce(500)
            .filter { query ->
                // Solo busca si el texto no está vacío
                return@filter query.isNotBlank()
            }
            // Evita buscar lo mismo dos veces
            .distinctUntilChanged()
            .flatMapLatest { query ->
                // Ejecuta la búsqueda y cancela la anterior si hay una nueva
                flow {
                    emit(BooksApi.retrofitService.searchBooks(query))
                }
            }
            .onEach { result ->
                // Actualiza la lista de libros con el resultado
                bookList = result.items ?: emptyList()
                // Oculta el indicador de carga
                isLoading = false
            }
            // Inicia el Flow en el scope del ViewModel
            .launchIn(viewModelScope)
    }

//    fun searchBooks(query: String) {
//        if (query.isNotBlank()) {
//            viewModelScope.launch {
//                isLoading = true
//                try {
//                    val result = BooksApi.retrofitService.searchBooks(query)
//                    bookList = result.items ?: emptyList()
//                } catch (e: Exception) {
//                    // Maneja el error (p.ej., mostrar un mensaje en la UI)
//                    println("Error al buscar libros: ${e.message}")
//                    bookList = emptyList()
//                } finally {
//                    isLoading = false
//                }
//            }
//        } else {
//            bookList = emptyList()
//        }
//    }

    fun onSearchTextChanged(query: String) {
        _searchText.value = query
        if (query.isNotBlank()) {
            // Muestra el indicador de carga inmediatamente
            isLoading = true
        } else {
            isLoading = false
            // Limpia la lista si la búsqueda está vacía
            bookList = emptyList()
        }
    }

}