package com.example.bookjournal.books.external.google

import androidx.lifecycle.ViewModel
import com.example.bookjournal.ui.navegation.Destination
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class EstadoGlobalViewModel : ViewModel() {
    private var _pantalla = MutableStateFlow(Destination.BUSQUEDA)
    val pantalla = _pantalla.asStateFlow()


    fun pantallaActual(pantalla: Destination) {
        this._pantalla.value = pantalla
    }
}