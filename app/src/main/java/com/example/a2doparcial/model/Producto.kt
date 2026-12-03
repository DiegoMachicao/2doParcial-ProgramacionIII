package com.example.a2doparcial.model

/**
 * Modelo del dominio: Representación ligera de un Producto para listas.
 */
data class ProductoResumen(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val categoria: String,
    val precioUsd: Double,
    val precioEur: Double = 0.0,
    val precioBob: Double = 0.0,
    val rating: Double,
    val imagenUrl: String
)

/**
 * Modelo del dominio: Detalle completo de un producto.
 */
data class ProductoDetalle(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val categoria: String,
    val precioUsd: Double,
    val precioEur: Double = 0.0,
    val precioBob: Double = 0.0,
    val descuentoPorcentaje: Double,
    val rating: Double,
    val stock: Int,
    val marca: String,
    val imagenUrl: String
) {
    fun aResumen(): ProductoResumen = ProductoResumen(
        id = id,
        titulo = titulo,
        descripcion = descripcion,
        categoria = categoria,
        precioUsd = precioUsd,
        precioEur = precioEur,
        precioBob = precioBob,
        rating = rating,
        imagenUrl = imagenUrl
    )
}

/**
 * Modelo compuesto: Integra la información de un Producto con sus reseñas/posts.
 */
data class ProductoConResenas(
    val producto: ProductoDetalle,
    val resenas: List<ResenaProducto>
)
