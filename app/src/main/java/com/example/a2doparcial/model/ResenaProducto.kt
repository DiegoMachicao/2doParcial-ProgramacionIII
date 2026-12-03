package com.example.a2doparcial.model

/**
 * Modelo del dominio: Reseña u opinión de producto derivada de los posts de JSONPlaceholder.
 */
data class ResenaProducto(
    val id: Int,
    val productoId: Int,
    val usuarioId: Int,
    val titulo: String,
    val contenido: String
)
