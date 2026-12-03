package com.example.a2doparcial.data

import com.example.a2doparcial.model.ProductoDetalle
import com.example.a2doparcial.model.ProductoResumen
import com.example.a2doparcial.model.TasaCambio
import com.example.a2doparcial.util.Resultado
import kotlinx.coroutines.flow.Flow

/**
 * Interfaz para el Repositorio 1 (DummyJSON + Frankfurter + Room Persistence).
 */
interface IProductoMercadoRepository {
    fun observarProductos(): Flow<List<ProductoResumen>>
    fun observarTasas(): Flow<TasaCambio?>
    suspend fun hayProductosGuardados(): Boolean
    suspend fun obtenerProductoGuardado(id: Int): ProductoResumen?
    suspend fun guardarProducto(producto: ProductoResumen)
    suspend fun eliminarProducto(id: Int)
    suspend fun cargarSiguientePagina(limite: Int = 30): Resultado<Int>
    suspend fun actualizarTasas(): Resultado<TasaCambio>
    suspend fun obtenerDetalleProducto(id: Int): Resultado<ProductoDetalle>
}
