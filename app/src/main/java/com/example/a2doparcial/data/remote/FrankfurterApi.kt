package com.example.a2doparcial.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Interfaz Retrofit para Frankfurter API (https://api.frankfurter.dev/v2/rates)
 */
interface FrankfurterApi {

    @GET("v2/rates")
    suspend fun obtenerTasas(
        @Query("base") base: String = "USD",
        @Query("quotes") quotes: String = "EUR,BOB"
    ): FrankfurterResponseDto
}
