package com.example.guiabillar.data

import androidx.lifecycle.ViewModel
import com.example.guiabillar.screen.ModoDeJuego
import com.example.guiabillar.screen.listaModosDeJuego
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ReglasViewModel : ViewModel() {

    private val _modosDeJuego = MutableStateFlow<List<ModoDeJuego>>(emptyList())
    val modosDeJuego: StateFlow<List<ModoDeJuego>> = _modosDeJuego

    init {
        cargarModos()
    }

    private fun cargarModos() {
        _modosDeJuego.value = listaModosDeJuego()
    }
}
