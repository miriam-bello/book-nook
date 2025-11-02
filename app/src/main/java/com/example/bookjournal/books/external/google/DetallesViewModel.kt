package com.example.bookjournal.books.external.google

import androidx.lifecycle.ViewModel
import com.example.bookjournal.ui.navegation.Destination
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class DetallesViewModel : ViewModel() {
    var libro: BookItem? = null;
    private var _addingBook = MutableStateFlow(false);
    val addingBook = _addingBook.asStateFlow()


    fun addingBook(addingBook: Boolean) {
        this._addingBook.value = addingBook
    }

    fun selectedBook(bookItem: BookItem) {
        libro = bookItem
    }
}