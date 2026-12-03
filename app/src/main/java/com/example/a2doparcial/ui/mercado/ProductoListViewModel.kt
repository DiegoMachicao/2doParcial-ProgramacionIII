package com.example.a2doparcial.ui.mercado

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.a2doparcial.data.FavoritosRepository
import com.example.a2doparcial.data.IProductoMercadoRepository
import com.example.a2doparcial.data.ProductoMercadoRepository
import com.example.a2doparcial.data.local.MercadoDatabase
import com.example.a2doparcial.model.ProductoResumen
import com.example.a2doparcial.util.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private data class EstadoRed(
    val cargando: Boolean = true,
    val error: String? = null,
    val hayMas: Boolean = true
)

/**
 * ViewModel para la pantalla principal de Mercado (Repositorio 1).
 */
class ProductoListViewModel(
    application: Application,
    private val mercadoRepo: IProductoMercadoRepository = ProductoMercadoRepository(
        productoCacheDao = MercadoDatabase.obtener(application).productoCacheDao(),
        tasaCambioDao = MercadoDatabase.obtener(application).tasaCambioDao()
    ),
    private val favoritosRepo: FavoritosRepository = FavoritosRepository(
        favoritoDao = MercadoDatabase.obtener(application).productoFavoritoDao()
    )
) : AndroidViewModel(application) {

    private val _estadoRed = MutableStateFlow(EstadoRed())
    private val _monedaSeleccionada = MutableStateFlow("USD")

    val uiState: StateFlow<ProductoListUiState> = combine(
        mercadoRepo.observarProductos(),
        _estadoRed,
        favoritosRepo.observarIds(),
        _monedaSeleccionada
    ) { productos, red, favoritosIds, moneda ->
        ProductoListUiState(
            productos = productos,
            cargando = red.cargando,
            error = red.error,
            hayMas = red.hayMas,
            favoritosIds = favoritosIds,
            monedaSeleccionada = moneda
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ProductoListUiState(cargando = true)
    )

    init {
        inicializarDatos()
    }

    private fun inicializarDatos() {
        viewModelScope.launch {
            mercadoRepo.actualizarTasas()
            if (mercadoRepo.hayProductosGuardados()) {
                _estadoRed.update { it.copy(cargando = false) }
            } else {
                cargarSiguientePagina()
            }
        }
    }

    fun cargarMas() {
        val red = _estadoRed.value
        if (red.cargando || !red.hayMas) return
        _estadoRed.update { it.copy(cargando = true, error = null) }
        viewModelScope.launch {
            cargarSiguientePagina()
        }
    }

    private suspend fun cargarSiguientePagina() {
        when (val res = mercadoRepo.cargarSiguientePagina()) {
            is Resultado.Exito -> _estadoRed.update {
                it.copy(cargando = false, error = null, hayMas = res.datos > 0)
            }
            is Resultado.Error -> _estadoRed.update {
                it.copy(cargando = false, error = res.mensaje)
            }
        }
    }

    fun cambiarMoneda(moneda: String) {
        _monedaSeleccionada.value = moneda
    }

    fun alternarFavorito(producto: ProductoResumen) {
        val esFav = producto.id in uiState.value.favoritosIds
        viewModelScope.launch {
            if (esFav) favoritosRepo.quitar(producto.id)
            else favoritosRepo.agregar(producto)
        }
    }
}
