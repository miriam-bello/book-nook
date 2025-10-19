package com.example.bookjournal.data

import com.example.bookjournal.model.Libro


//lista mutabla para todos siempre
val bookList = mutableListOf(
    Libro(
        1,
        "Titulo 1",
        "autor 1",
        "sinopsis titutlo 1",
        "Editorial 1",
        "Terror",
        250,
        "02/01/1993",
        4,
        null
    ),

    Libro(
        2,
        "Titulo 2",
        "autor 2",
        "sinopsis titutlo 2",
        "Editorial 2",
        "Comedia",
        222,
        "02/02/1992",
        4,
        null
    )

)