package com.example.bookjournal.books.model

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.TypeConverter
import com.example.bookjournal.books.external.google.ImageLink
@Entity(
    indices = [Index(value = ["googleId"], unique = true)]
)
data class Libro(
    @PrimaryKey(autoGenerate = true)
    val id: Long? = null,
    val googleId: String?,
    val titulo: String,
    val autor: List<String>?,
    val sinopsis: String?,
    val editorial: String?,
    val genero: List<String>?,
    val paginas: Int?,
    val fechaPublicacion: String?,
    val valoracion: Int?,
    @Embedded
    val cover: ImageLink?,
    val idioma: String?,
    val puntacion: Int?,
    val spicy: Int?,
    val resenha: String?,
    val esFavorito: Boolean?,
    val esRecomendado: Boolean?,
    val estatus: Estatus
)

enum class Estatus {
    LEIDO,
    LEYENDO,
    PENDIENTE
}

data class Sprites(
    val front_default: String
)

class Converters {
    @TypeConverter
    fun fromStringList(value: String?): List<String>? {
        // Splits the single string back into a list of strings
        return value?.split(',')?.map { it.trim() }
    }

    @TypeConverter
    fun toStringList(list: List<String>?): String? {
        // Joins the list of strings into a single comma-separated string
        return list?.joinToString(",")
    }
}