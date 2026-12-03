package com.example.a2doparcial.ui.detalle

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.a2doparcial.data.FavoritosRepository
import com.example.a2doparcial.data.IProductoMercadoRepository
import com.example.a2doparcial.data.ProductoMercadoRepository
import com.example.a2doparcial.data.local.MercadoDatabase
import com.example.a2doparcial.util.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel para la pantalla de detalle del producto (Repositorio 1).
 */
class ProductoDetailViewModel(
    application: Application,
    savedStateHandle: SavedStateHandle
) : AndroidViewModel(application) {

    private val productoId: Int = checkNotNull(savedStateHandle.get<Int>("productoId"))

    private val mercadoRepo: IProductoMercadoRepository = ProductoMercadoRepository(
        productoCacheDao = MercadoDatabase.obtener(application).productoCacheDao(),
        tasaCambioDao = MercadoDatabase.obtener(application).tasaCambioDao()
    )

    private val favoritosRepo: FavoritosRepository = FavoritosRepository(
        favoritoDao = MercadoDatabase.obtener(application).productoFavoritoDao()
    )

    private val _estadoBase = MutableStateFlow(ProductoDetailUiState())

    val uiState: StateFlow<ProductoDetailUiState> = combine(
        _estadoBase,
        favoritosRepo.observarIds()
    ) { estado, ids ->
        estado.copy(esFavorito = productoId in ids)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ProductoDetailUiState()
    )

    init {
        cargarDetalle()
    }

    fun cargarDetalle() {
        _estadoBase.update { it.copy(cargando = true, error = null) }
        viewModelScope.launch {
            when (val res = mercadoRepo.obtenerDetalleProducto(productoId)) {
                is Resultado.Exito -> _estadoBase.update {
                    it.copy(producto = res.datos, cargando = false)
                }
                is Resultado.Error -> _estadoBase.update {
                    it.copy(error = res.mensaje, cargando = false)
                }
            }
        }
    }

    fun alternarFavorito() {
        val prod = uiState.value.producto ?: return
        val esFav = uiState.value.esFavorito
        viewModelScope.launch {
            if (esFav) favoritosRepo.quitar(prod.id)
            else favoritosRepo.agregar(prod.aResumen())
        }
    }
}
