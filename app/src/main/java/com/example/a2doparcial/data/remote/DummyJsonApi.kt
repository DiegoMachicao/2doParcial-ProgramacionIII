package com.example.a2doparcial.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Interfaz Retrofit para API DummyJSON (https://dummyjson.com/products)
 */
interface DummyJsonApi {

    @GET("products")
    suspend fun obtenerProductos(
        @Query("limit") limite: Int = 30,
        @Query("skip") offset: Int = 0
    ): ProductListResponseDto

    @GET("products/{id}")
    suspend fun obtenerProductoPorId(
        @Path("id") id: Int
    ): ProductDto
}
