package com.example.a2doparcial.data

import com.example.a2doparcial.data.remote.DummyJsonApi
import com.example.a2doparcial.data.remote.JsonPlaceholderApi
import com.example.a2doparcial.data.remote.RetrofitClient
import com.example.a2doparcial.model.ProductoConResenas
import com.example.a2doparcial.util.Resultado
import java.io.IOException
import kotlinx.coroutines.CancellationException
import retrofit2.HttpException

/**
 * Implementación del Repositorio 2: Integra DummyJSON y JSONPlaceholder API.
 * Combina los datos de un producto de DummyJSON con los posts/reseñas de JSONPlaceholder.
 */
class ProductoResenaRepository(
    private val dummyJsonApi: DummyJsonApi = RetrofitClient.dummyJsonApi,
    private val jsonPlaceholderApi: JsonPlaceholderApi = RetrofitClient.jsonPlaceholderApi
) : IProductoResenaRepository {

    override suspend fun obtenerProductoConResenas(productoId: Int): Resultado<ProductoConResenas> = try {
        val productoDto = dummyJsonApi.obtenerProductoPorId(productoId)
        val postsDto = jsonPlaceholderApi.obtenerPosts(limite = 20)

        val productoDetalle = productoDto.aDetalle()
        val resenas = postsDto.map { it.aResena(productoId = productoId) }

        Resultado.Exito(
            ProductoConResenas(
                producto = productoDetalle,
                resenas = resenas
            )
        )
    } catch (e: CancellationException) {
        throw e
    } catch (e: HttpException) {
        Resultado.Error("Error al obtener datos: código ${e.code()}")
    } catch (e: IOException) {
        Resultado.Error("Sin conexión a internet. Revisa tu red.")
    } catch (e: Exception) {
        Resultado.Error("Error inesperado: ${e.localizedMessage ?: "desconocido"}")
    }
}
