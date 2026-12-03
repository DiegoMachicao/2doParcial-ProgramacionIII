package com.example.a2doparcial.ui.favoritos

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.a2doparcial.data.FavoritosRepository
import com.example.a2doparcial.data.local.MercadoDatabase
import com.example.a2doparcial.model.ProductoResumen
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel para la pantalla de Productos Favoritos (persistencia Room).
 */
class FavoritosViewModel(application: Application) : AndroidViewModel(application) {

    private val favoritosRepo: FavoritosRepository = FavoritosRepository(
        favoritoDao = MercadoDatabase.obtener(application).productoFavoritoDao()
    )

    val uiState: StateFlow<FavoritosUiState> = favoritosRepo.observarFavoritos()
        .map { lista -> FavoritosUiState(favoritos = lista, cargando = false) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = FavoritosUiState()
        )

    fun quitar(producto: ProductoResumen) {
        viewModelScope.launch {
            favoritosRepo.quitar(producto.id)
        }
    }
}
