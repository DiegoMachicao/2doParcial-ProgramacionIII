package com.example.a2doparcial.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductoCacheDao {

    @Query("SELECT * FROM productos_cache ORDER BY id ASC")
    fun observarTodos(): Flow<List<ProductoCacheEntity>>

    @Query("SELECT COUNT(*) FROM productos_cache")
    suspend fun contar(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodos(productos: List<ProductoCacheEntity>)

    @Query("SELECT * FROM productos_cache WHERE id = :id")
    suspend fun obtenerPorId(id: Int): ProductoCacheEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardar(producto: ProductoCacheEntity)

    @Query("DELETE FROM productos_cache WHERE id = :id")
    suspend fun eliminarPorId(id: Int)

    @Query("DELETE FROM productos_cache")
    suspend fun eliminarTodos()
}
