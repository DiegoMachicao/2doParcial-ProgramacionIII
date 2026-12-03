package com.example.a2doparcial.ui.detalle

import com.example.a2doparcial.model.ProductoDetalle

/**
 * Estado inmutable para la pantalla de detalle de producto.
 */
data class ProductoDetailUiState(
    val producto: ProductoDetalle? = null,
    val cargando: Boolean = true,
    val error: String? = null,
    val esFavorito: Boolean = false
)
