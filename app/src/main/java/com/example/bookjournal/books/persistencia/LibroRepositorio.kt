package com.example.bookjournal.books.persistencia

import androidx.room.Delete
import com.example.bookjournal.books.model.Libro
import kotlinx.coroutines.flow.Flow

interface LibroRepositorio {
    fun getLibro(): Flow<List<Libro>>
    suspend fun insertLibro(libro: Libro)
    suspend fun deleteLibro(libro: Libro)
}

class LibroRepositorioImpl(private val dao: LibroDao) : LibroRepositorio {
    override fun getLibro(): Flow<List<Libro>> {
        return dao.getLibro()
    }

    override suspend fun insertLibro(libro: Libro) {
        dao.insertLibro(libro)
    }

    override suspend fun deleteLibro(libro: Libro) {
        dao.deleteLibro(libro)
    }
}