package com.example.a2doparcial.ui.resenas

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.a2doparcial.data.IProductoResenaRepository
import com.example.a2doparcial.data.ProductoResenaRepository
import com.example.a2doparcial.util.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel para la pantalla de Reseñas (Repositorio 2: DummyJSON + JSONPlaceholder).
 */
class ProductoResenaViewModel(
    application: Application,
    savedStateHandle: SavedStateHandle
) : AndroidViewModel(application) {

    private val productoId: Int = checkNotNull(savedStateHandle.get<Int>("productoId"))
    private val resenaRepo: IProductoResenaRepository = ProductoResenaRepository()

    private val _uiState = MutableStateFlow(ProductoResenaUiState())
    val uiState: StateFlow<ProductoResenaUiState> = _uiState.asStateFlow()

    init {
        cargarResenas()
    }

    fun cargarResenas() {
        _uiState.update { it.copy(cargando = true, error = null) }
        viewModelScope.launch {
            when (val res = resenaRepo.obtenerProductoConResenas(productoId)) {
                is Resultado.Exito -> _uiState.update {
                    it.copy(productoConResenas = res.datos, cargando = false)
                }
                is Resultado.Error -> _uiState.update {
                    it.copy(error = res.mensaje, cargando = false)
                }
            }
        }
    }
}
