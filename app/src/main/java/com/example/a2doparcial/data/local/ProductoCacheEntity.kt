package com.example.a2doparcial.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad Room para la caché local de productos (Fuente Única de Verdad en Repositorio 1)
 */
@Entity(tableName = "productos_cache")
data class ProductoCacheEntity(
    @PrimaryKey
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val categoria: String,
    val precioUsd: Double,
    val rating: Double,
    val imagenUrl: String
)
