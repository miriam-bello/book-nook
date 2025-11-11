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
    fun getLibro(): Flow<List<Libro>>

    @Upsert
    suspend fun insertLibro(libro: Libro)

    @Delete
    suspend fun deleteLibro(libro: Libro)
}

