package com.example.bookjournal.books.persistencia

import android.content.Context

class AppContainer(context: Context) {
    private val libroDatabase = LibroDatabase.getDatabase(context)
    private val libroDao = libroDatabase.libroDao()
    private val libroRepositorio = LibroRepositorioImpl(libroDao)

    fun provideLibroRepositorio(): LibroRepositorio {
        return libroRepositorio
    }
}