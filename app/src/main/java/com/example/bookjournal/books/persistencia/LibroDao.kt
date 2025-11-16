package com.example.bookjournal.books.persistencia

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import com.example.bookjournal.books.model.Libro
import kotlinx.coroutines.flow.Flow

@Dao
interface LibroDao {
    @Query("SELECT * FROM libro")
    fun getLibros(): Flow<List<Libro>>

    @Query("SELECT * FROM libro WHERE googleId = :googleId")
    suspend fun getLibroPorGoogleId(googleId: String): Libro?

    @Upsert
    suspend fun _upsertLibro(libro: Libro)

    suspend fun upsertLibro(libro: Libro) {

        var libroAPersistir = libro

        println(libro.googleId)

        // Solo para libros que vienen de Google
        if (libro.googleId != null) {

            // El libro ya existe, actualízalo pero manteniendo su ID original
            // Esto es importante para no perder relaciones futuras
            val libroExistente = getLibroPorGoogleId(libro.googleId)


            if (libroExistente != null) {
                libroAPersistir = libro.copy(id = libroExistente.id)
            }

        }

        _upsertLibro(libroAPersistir)


    }

    @Delete
    suspend fun deleteLibro(libro: Libro)
}

