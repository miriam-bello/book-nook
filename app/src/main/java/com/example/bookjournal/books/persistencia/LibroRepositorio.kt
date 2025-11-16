package com.example.bookjournal.books.persistencia

import com.example.bookjournal.books.model.Libro
import kotlinx.coroutines.flow.Flow

interface LibroRepositorio {
    fun getLibros(): Flow<List<Libro>>
    suspend fun insertLibro(libro: Libro)
    suspend fun deleteLibro(libro: Libro)
}

class LibroRepositorioImpl(private val dao: LibroDao) : LibroRepositorio {
    override fun getLibros(): Flow<List<Libro>> {
        return dao.getLibros()
    }

    override suspend fun insertLibro(libro: Libro) {
        dao.upsertLibro(libro)
    }

    override suspend fun deleteLibro(libro: Libro) {
        dao.deleteLibro(libro)
    }
}