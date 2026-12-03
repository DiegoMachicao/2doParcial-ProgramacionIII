package com.example.a2doparcial.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad Room para la caché de tasas de cambio (EUR, BOB).
 */
@Entity(tableName = "tasas_cambio_cache")
data class TasaCambioEntity(
    @PrimaryKey
    val base: String = "USD",
    val tasaEur: Double,
    val tasaBob: Double,
    val fecha: String,
    val guardadoEn: Long = System.currentTimeMillis()
)
