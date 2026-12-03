package com.example.a2doparcial.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TasaCambioDao {

    @Query("SELECT * FROM tasas_cambio_cache WHERE base = :base LIMIT 1")
    fun observarTasa(base: String = "USD"): Flow<TasaCambioEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(tasa: TasaCambioEntity)
}
