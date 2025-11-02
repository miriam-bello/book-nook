package com.example.bookjournal.books.external.google

import androidx.lifecycle.ViewModel

class DetallesViewModel : ViewModel() {
    var libro: BookItem? = null;

    fun selectedBook(bookItem: BookItem){
        libro = bookItem
    }
}