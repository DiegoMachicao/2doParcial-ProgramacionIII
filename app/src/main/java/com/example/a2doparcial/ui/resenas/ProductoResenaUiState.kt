package com.example.a2doparcial.ui.resenas

import com.example.a2doparcial.model.ProductoConResenas

/**
 * Estado inmutable para la pantalla de Reseñas / Comunidad (Repositorio 2).
 */
data class ProductoResenaUiState(
    val productoConResenas: ProductoConResenas? = null,
    val cargando: Boolean = true,
    val error: String? = null
)
