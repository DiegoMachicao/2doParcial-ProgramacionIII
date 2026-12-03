package com.example.a2doparcial.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        ProductoCacheEntity::class,
        TasaCambioEntity::class,
        ProductoFavoritoEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class MercadoDatabase : RoomDatabase() {

    abstract fun productoCacheDao(): ProductoCacheDao
    fun productDao(): ProductDao = productoCacheDao()
    abstract fun tasaCambioDao(): TasaCambioDao
    abstract fun productoFavoritoDao(): ProductoFavoritoDao

    companion object {
        @Volatile
        private var instancia: MercadoDatabase? = null

        fun obtener(context: Context): MercadoDatabase =
            instancia ?: synchronized(this) {
                instancia ?: Room.databaseBuilder(
                    context.applicationContext,
                    MercadoDatabase::class.java,
                    "mercado.db"
                ).build().also { instancia = it }
            }
    }
}
