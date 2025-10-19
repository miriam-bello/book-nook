package com.example.bookjournal.model

import java.sql.Date

data class Libro(
    val id: Int,
    val titulo: String,
    val autor: String,
    val Sinopsis: String,
    val editorial: String,
    val genero: String,
    val paginas: Int,
    val fechaPublicacion: String,
    val valoracion: Int,
    val cover: Sprites?
)


data class Sprites(
    val front_default: String
)

