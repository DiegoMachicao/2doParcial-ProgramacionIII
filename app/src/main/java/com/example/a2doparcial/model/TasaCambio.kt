package com.example.a2doparcial.model

/**
 * Modelo del dominio: Representación de las tasas de cambio desde USD hacia EUR y BOB.
 */
data class TasaCambio(
    val base: String = "USD",
    val tasaEur: Double,
    val tasaBob: Double,
    val fecha: String
)
