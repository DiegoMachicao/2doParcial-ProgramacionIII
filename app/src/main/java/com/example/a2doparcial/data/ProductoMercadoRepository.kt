package com.example.a2doparcial.data

import com.example.a2doparcial.data.local.ProductoCacheDao
import com.example.a2doparcial.data.local.TasaCambioDao
import com.example.a2doparcial.data.remote.DummyJsonApi
import com.example.a2doparcial.data.remote.FrankfurterApi
import com.example.a2doparcial.data.remote.RetrofitClient
import com.example.a2doparcial.model.ProductoDetalle
import com.example.a2doparcial.model.ProductoResumen
import com.example.a2doparcial.model.TasaCambio
import com.example.a2doparcial.util.Resultado
import java.io.IOException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import retrofit2.HttpException

/**
 * Implementación del Repositorio 1: Integre DummyJSON, Frankfurter API y Room.
 * Sigue el patrón Offline-First y Fuente Única de Verdad:
 * - La pantalla lee productos de Room combined con las tasas de cambio guardadas.
 * - La red únicamente alimenta la base de datos local.
 */
class ProductoMercadoRepository(
    private val productoCacheDao: ProductoCacheDao,
    private val tasaCambioDao: TasaCambioDao,
    private val dummyJsonApi: DummyJsonApi = RetrofitClient.dummyJsonApi,
    private val frankfurterApi: FrankfurterApi = RetrofitClient.frankfurterApi
) : IProductoMercadoRepository {

    override fun observarProductos(): Flow<List<ProductoResumen>> = combine(
        productoCacheDao.observarTodos(),
        tasaCambioDao.observarTasa("USD")
    ) { productosCache, tasaEntity ->
        val tasaEur = tasaEntity?.tasaEur ?: 0.0
        val tasaBob = tasaEntity?.tasaBob ?: 0.0
        productosCache.map { it.aResumen(tasaEur = tasaEur, tasaBob = tasaBob) }
    }

    override fun observarTasas(): Flow<TasaCambio?> = tasaCambioDao.observarTasa("USD").map {
        it?.aDominio()
    }

    override suspend fun hayProductosGuardados(): Boolean = productoCacheDao.contar() > 0

    override suspend fun obtenerProductoGuardado(id: Int): ProductoResumen? =
        productoCacheDao.obtenerPorId(id)?.aResumen()

    override suspend fun guardarProducto(producto: ProductoResumen) {
        productoCacheDao.guardar(producto.aEntidadCache())
    }

    override suspend fun eliminarProducto(id: Int) {
        productoCacheDao.eliminarPorId(id)
    }

    override suspend fun cargarSiguientePagina(limite: Int): Resultado<Int> = ejecutarOperacionRed {
        val offset = productoCacheDao.contar()
        val respuesta = dummyJsonApi.obtenerProductos(limite = limite, offset = offset)
        val entidades = respuesta.products.map { it.aEntidadCache() }
        productoCacheDao.insertarTodos(entidades)
        respuesta.products.size
    }

    override suspend fun actualizarTasas(): Resultado<TasaCambio> = ejecutarOperacionRed {
        val respuesta = frankfurterApi.obtenerTasas(base = "USD", quotes = "EUR,BOB")
        val entidad = respuesta.aEntidad()
        tasaCambioDao.insertar(entidad)
        entidad.aDominio()
    }

    override suspend fun obtenerDetalleProducto(id: Int): Resultado<ProductoDetalle> = ejecutarOperacionRed {
        val dto = dummyJsonApi.obtenerProductoPorId(id)
        val tasaEntity = try {
            frankfurterApi.obtenerTasas(base = "USD", quotes = "EUR,BOB").aEntidad().also {
                tasaCambioDao.insertar(it)
            }
        } catch (_: Exception) {
            null
        }
        val tasaEur = tasaEntity?.tasaEur ?: 0.0
        val tasaBob = tasaEntity?.tasaBob ?: 0.0
        productoCacheDao.guardar(dto.aEntidadCache())
        dto.aDetalle(tasaEur = tasaEur, tasaBob = tasaBob)
    }

    private suspend fun <T> ejecutarOperacionRed(bloque: suspend () -> T): Resultado<T> = try {
        Resultado.Exito(bloque())
    } catch (e: CancellationException) {
        throw e
    } catch (e: HttpException) {
        Resultado.Error("Error en el servidor: código ${e.code()}")
    } catch (e: IOException) {
        Resultado.Error("Sin conexión a internet. Verifique su red.")
    } catch (e: Exception) {
        Resultado.Error("Error inesperado: ${e.localizedMessage ?: "desconocido"}")
    }
}
