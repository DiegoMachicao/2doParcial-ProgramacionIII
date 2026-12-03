package com.example.a2doparcial.data

import com.example.a2doparcial.data.local.ProductoFavoritoDao
import com.example.a2doparcial.model.ProductoResumen
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Repositorio local para la gestión de productos favoritos guardados en Room.
 */
class FavoritosRepository(
    private val favoritoDao: ProductoFavoritoDao
) {
    fun observarFavoritos(): Flow<List<ProductoResumen>> = favoritoDao.observarFavoritos().map { lista ->
        lista.map { it.aResumen() }
    }

    fun observarIds(): Flow<Set<Int>> = favoritoDao.observarIdsFavoritos().map { ids ->
        ids.toSet()
    }

    suspend fun agregar(producto: ProductoResumen) = favoritoDao.insertar(producto.aEntidadFavorito())

    suspend fun quitar(id: Int) = favoritoDao.eliminarPorId(id)
}
