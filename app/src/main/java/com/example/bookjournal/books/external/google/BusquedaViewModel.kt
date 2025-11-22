package com.example.bookjournal.books.external.google

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class BusquedaViewModel : ViewModel() {
    var bookList: List<BookItem> by mutableStateOf(emptyList())
        private set

    var isLoading: Boolean by mutableStateOf(false)
        private set

    var noResultsFound: Boolean by mutableStateOf(false)
        private set

    var isError: Boolean by mutableStateOf(false)
        private set
        
    // Paginación
    private var currentQuery: String = ""
    private var currentOrderBy: String = "relevance"
    private var currentPage = 0
    private val pageSize = 20
    private var endReached = false
    
    private var searchJob: Job? = null

    init {
        // Carga inicial
        loadNewReleases()
    }

    fun loadNewReleases() {
        buscarEnGoogle("libros", "newest")
    }

    fun buscarEnGoogle(query: String, orderBy: String = "relevance") {
        // Cancelamos cualquier búsqueda anterior pendiente (debounce manual)
        searchJob?.cancel()
        
        // Si la query está vacía no buscamos nada o reseteamos
        if (query.isBlank()) {
            if (currentQuery != "libros") loadNewReleases()
            return
        }

        // Iniciamos una nueva corrutina para la búsqueda
        searchJob = viewModelScope.launch {
            // Pequeño debounce
            delay(500)
            
            // Reseteamos estado para nueva búsqueda
            currentQuery = query
            currentOrderBy = orderBy
            currentPage = 0
            endReached = false
            noResultsFound = false
            isError = false
            isLoading = true
            bookList = emptyList() // Limpiamos la lista anterior visualmente

            try {
                val result = BooksApi.retrofitService.searchBooks(
                    query = currentQuery,
                    orderBy = currentOrderBy,
                    startIndex = 0,
                    maxResults = pageSize
                )
                
                val items = result.items ?: emptyList()
                bookList = items
                noResultsFound = items.isEmpty()
                
                // Si devolvió menos de lo que pedimos, probablemente no hay más
                if (items.size < pageSize) {
                    endReached = true
                }
                
            } catch (e: Exception) {
                isError = true
            } finally {
                isLoading = false
            }
        }
    }
    
    fun loadNextItems() {
        // Si ya estamos cargando o ya no hay más resultados, no hacemos nada
        if (isLoading || endReached) return

        viewModelScope.launch {
            isLoading = true
            try {
                // Aumentamos el índice
                currentPage++
                val startIndex = currentPage * pageSize
                
                val result = BooksApi.retrofitService.searchBooks(
                    query = currentQuery,
                    orderBy = currentOrderBy,
                    startIndex = startIndex,
                    maxResults = pageSize
                )
                
                val newItems = result.items ?: emptyList()
                
                if (newItems.isNotEmpty()) {
                    // Añadimos los nuevos a la lista existente
                    bookList = bookList + newItems
                } else {
                    endReached = true
                }
                
                if (newItems.size < pageSize) {
                    endReached = true
                }
                
            } catch (e: Exception) {
                // Si falla la paginación, simplemente no mostramos más por ahora
                // Podrías manejar un estado de error específico para paginación si quisieras
            } finally {
                isLoading = false
            }
        }
    }
}
