package com.example.a2doparcial.data.remote

import com.google.gson.annotations.SerializedName

/**
 * DTO para la respuesta paginada de DummyJSON: GET /products
 */
data class ProductListResponseDto(
    val products: List<ProductDto>,
    val total: Int,
    val skip: Int,
    val limit: Int
)

/**
 * DTO para un producto de DummyJSON: GET /products/{id} o ítem de la lista
 */
data class ProductDto(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val price: Double,
    @SerializedName("discountPercentage") val discountPercentage: Double = 0.0,
    val rating: Double = 0.0,
    val stock: Int = 0,
    val brand: String? = null,
    val thumbnail: String? = null,
    val images: List<String> = emptyList()
)
