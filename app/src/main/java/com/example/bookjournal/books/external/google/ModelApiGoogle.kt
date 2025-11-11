package com.example.bookjournal.books.external.google

// Representa la respuesta completa de la API
data class BooksApiResponse(
    val items: List<BookItem>?
)

// Representa un libro individual en la lista de resultados
data class BookItem(
    val id: String,
    val volumeInfo: VolumeInfo
)

// Contiene la información detallada del libro
data class VolumeInfo(
    val title: String,
    val authors: List<String>?,
    val description: String?,
    val imageLinks: ImageLink?,
    val pageCount: Int?,
    val industryIdentifiers: List<Identifier>?,
    val publishedDate: String?,
    val publisher: String?,
    val categories: List<String>?,
    val language: String?
)

data class Identifier(
    val type: String,
    val identifier: String
)

// Contiene las URLs de las imágenes de la portada
data class ImageLink(
    val smallThumbnail: String?,
    val thumbnail: String?
)