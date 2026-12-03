package com.example.a2doparcial.ui.mercado

import com.example.a2doparcial.model.ProductoResumen

/**
 * Estado inmutable de la pantalla de lista de mercado (Repositorio 1).
 */
data class ProductoListUiState(
    val productos: List<ProductoResumen> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null,
    val hayMas: Boolean = true,
    val favoritosIds: Set<Int> = emptySet(),
    val monedaSeleccionada: String = "USD" // "USD", "EUR", "BOB"
)
