package com.example.a2doparcial.data.remote

/**
 * DTO para la respuesta de Frankfurter API: GET /v2/rates?base=USD&quotes=EUR,BOB
 */
data class FrankfurterResponseDto(
    val amount: Double = 1.0,
    val base: String = "USD",
    val date: String,
    val rates: Map<String, Double> = emptyMap()
)
