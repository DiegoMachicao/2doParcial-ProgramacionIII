package com.example.a2doparcial.ui.favoritos

import com.example.a2doparcial.model.ProductoResumen

/**
 * Estado inmutable para la pantalla de Productos Favoritos.
 */
data class FavoritosUiState(
    val favoritos: List<ProductoResumen> = emptyList(),
    val cargando: Boolean = true
)
