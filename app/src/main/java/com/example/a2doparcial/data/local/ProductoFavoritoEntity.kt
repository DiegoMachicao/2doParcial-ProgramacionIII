package com.example.a2doparcial.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad Room para los productos favoritos marcados por el usuario.
 */
@Entity(tableName = "productos_favoritos")
data class ProductoFavoritoEntity(
    @PrimaryKey
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val categoria: String,
    val precioUsd: Double,
    val rating: Double,
    val imagenUrl: String,
    val agregadoEn: Long = System.currentTimeMillis()
)
