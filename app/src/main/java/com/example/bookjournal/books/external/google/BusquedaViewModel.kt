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

    var listaCacheRomace: List<BookItem> by mutableStateOf(emptyList())
        private set
    var listaCacheFantasy: List<BookItem> by mutableStateOf(emptyList())
        private set
    var listaCacheMystery: List<BookItem> by mutableStateOf(emptyList())
        private set
    var listaCacheFiction: List<BookItem> by mutableStateOf(emptyList())
        private set
    var listaCacheHorror: List<BookItem> by mutableStateOf(emptyList())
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


    fun buquedaCacheFantasy() {
        if (listaCacheFantasy.isEmpty()) {
            buscarEnGoogle(
                "subject:fantasy",
                callback = { result -> listaCacheFantasy = bookList.toMutableList() })

        } else {
            bookList = listaCacheFantasy.toMutableList()
            endReached = false
            currentPage= 0
        }
    }

    fun buquedaCacheRomance() {
        if (listaCacheRomace.isEmpty()) {
            buscarEnGoogle(
                "subject:romance",
                callback = { result -> listaCacheRomace = bookList.toMutableList() })

        } else {
            bookList = listaCacheRomace.toMutableList()
            endReached = false
            currentPage= 0
        }
    }

    fun buquedaCacheMystery() {
        if (listaCacheMystery.isEmpty()) {
            buscarEnGoogle(
                "subject:mystery",
                callback = { result -> listaCacheMystery = bookList.toMutableList() })

        } else {
            bookList = listaCacheMystery.toMutableList()
            endReached = false
            currentPage= 0
        }
    }

    fun buquedaCacheHorror() {
        if (listaCacheHorror.isEmpty()) {
            buscarEnGoogle(
                "subject:horror",
                callback = { result -> listaCacheHorror = bookList.toMutableList() })

        } else {
            bookList = listaCacheHorror.toMutableList()
            endReached = false
            currentPage= 0
        }
    }


    fun buquedaCacheFiction() {
        if (listaCacheFiction.isEmpty()) {
            buscarEnGoogle(
                "subject:science fiction",
                callback = { result -> listaCacheFiction = bookList.toMutableList() })

        } else {
            bookList = listaCacheFiction.toMutableList()
            endReached = false
            currentPage= 0
        }
    }


    fun buscarEnGoogle(
        query: String,
        orderBy: String = "relevance",
        callback: (results: List<BookItem>) -> Unit = {}
    ) {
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
                callback(items)

                println(pageSize)
                println(items.size)
                println(endReached)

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
        println("isLoading: "+isLoading)
        if (isLoading || endReached) return


        viewModelScope.launch {
            isLoading = true
            try {
                // Aumentamos el índice
                currentPage++
                val startIndex = currentPage * pageSize

                println(currentPage)
                println(pageSize)
                println(startIndex)


                val result = BooksApi.retrofitService.searchBooks(
                    query = currentQuery,
                    orderBy = currentOrderBy,
                    startIndex = startIndex,
                    maxResults = pageSize
                )

                val newItems = result.items ?: emptyList()

                println(newItems.size)
                println(pageSize)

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
