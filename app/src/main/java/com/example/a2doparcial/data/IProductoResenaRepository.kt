package com.example.a2doparcial.data

import com.example.a2doparcial.model.ProductoConResenas
import com.example.a2doparcial.util.Resultado

/**
 * Interfaz para el Repositorio 2 (DummyJSON + JSONPlaceholder).
 */
interface IProductoResenaRepository {
    suspend fun obtenerProductoConResenas(productoId: Int): Resultado<ProductoConResenas>
}
