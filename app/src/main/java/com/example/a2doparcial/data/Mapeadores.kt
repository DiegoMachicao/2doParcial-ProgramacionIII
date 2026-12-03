package com.example.a2doparcial.data

import com.example.a2doparcial.data.local.ProductoCacheEntity
import com.example.a2doparcial.data.local.ProductoFavoritoEntity
import com.example.a2doparcial.data.local.TasaCambioEntity
import com.example.a2doparcial.data.remote.FrankfurterResponseDto
import com.example.a2doparcial.data.remote.PostDto
import com.example.a2doparcial.data.remote.ProductDto
import com.example.a2doparcial.model.ProductoDetalle
import com.example.a2doparcial.model.ProductoResumen
import com.example.a2doparcial.model.ResenaProducto
import com.example.a2doparcial.model.TasaCambio

// ProductDto (API DummyJSON) -> ProductoResumen (Dominio)
fun ProductDto.aResumen(tasaEur: Double = 0.0, tasaBob: Double = 0.0): ProductoResumen = ProductoResumen(
    id = id,
    titulo = title,
    descripcion = description,
    categoria = category,
    precioUsd = price,
    precioEur = if (tasaEur > 0) price * tasaEur else 0.0,
    precioBob = if (tasaBob > 0) price * tasaBob else 0.0,
    rating = rating,
    imagenUrl = thumbnail ?: images.firstOrNull() ?: ""
)

// ProductDto (API DummyJSON) -> ProductoDetalle (Dominio)
fun ProductDto.aDetalle(tasaEur: Double = 0.0, tasaBob: Double = 0.0): ProductoDetalle = ProductoDetalle(
    id = id,
    titulo = title,
    descripcion = description,
    categoria = category,
    precioUsd = price,
    precioEur = if (tasaEur > 0) price * tasaEur else 0.0,
    precioBob = if (tasaBob > 0) price * tasaBob else 0.0,
    descuentoPorcentaje = discountPercentage,
    rating = rating,
    stock = stock,
    marca = brand ?: "Genérica",
    imagenUrl = thumbnail ?: images.firstOrNull() ?: ""
)

// ProductDto -> ProductoCacheEntity (Room)
fun ProductDto.aEntidadCache(): ProductoCacheEntity = ProductoCacheEntity(
    id = id,
    titulo = title,
    descripcion = description,
    categoria = category,
    precioUsd = price,
    rating = rating,
    imagenUrl = thumbnail ?: images.firstOrNull() ?: ""
)

// ProductoResumen (Dominio) -> ProductoCacheEntity (Room)
fun ProductoResumen.aEntidadCache(): ProductoCacheEntity = ProductoCacheEntity(
    id = id,
    titulo = titulo,
    descripcion = descripcion,
    categoria = categoria,
    precioUsd = precioUsd,
    rating = rating,
    imagenUrl = imagenUrl
)

// ProductoCacheEntity (Room) -> ProductoResumen (Dominio)
fun ProductoCacheEntity.aResumen(tasaEur: Double = 0.0, tasaBob: Double = 0.0): ProductoResumen = ProductoResumen(
    id = id,
    titulo = titulo,
    descripcion = descripcion,
    categoria = categoria,
    precioUsd = precioUsd,
    precioEur = if (tasaEur > 0) precioUsd * tasaEur else 0.0,
    precioBob = if (tasaBob > 0) precioUsd * tasaBob else 0.0,
    rating = rating,
    imagenUrl = imagenUrl
)

// FrankfurterResponseDto (API Frankfurter) -> TasaCambio (Dominio)
fun FrankfurterResponseDto.aDominio(): TasaCambio = TasaCambio(
    base = base,
    tasaEur = rates["EUR"] ?: 0.0,
    tasaBob = rates["BOB"] ?: 0.0,
    fecha = date
)

// FrankfurterResponseDto -> TasaCambioEntity (Room)
fun FrankfurterResponseDto.aEntidad(): TasaCambioEntity = TasaCambioEntity(
    base = base,
    tasaEur = rates["EUR"] ?: 0.0,
    tasaBob = rates["BOB"] ?: 0.0,
    fecha = date
)

// TasaCambioEntity (Room) -> TasaCambio (Dominio)
fun TasaCambioEntity.aDominio(): TasaCambio = TasaCambio(
    base = base,
    tasaEur = tasaEur,
    tasaBob = tasaBob,
    fecha = fecha
)

// PostDto (API JSONPlaceholder) -> ResenaProducto (Dominio)
fun PostDto.aResena(productoId: Int): ResenaProducto = ResenaProducto(
    id = id,
    productoId = productoId,
    usuarioId = userId,
    titulo = title,
    contenido = body
)

// ProductoResumen -> ProductoFavoritoEntity (Room)
fun ProductoResumen.aEntidadFavorito(): ProductoFavoritoEntity = ProductoFavoritoEntity(
    id = id,
    titulo = titulo,
    descripcion = descripcion,
    categoria = categoria,
    precioUsd = precioUsd,
    rating = rating,
    imagenUrl = imagenUrl
)

// ProductoFavoritoEntity (Room) -> ProductoResumen (Dominio)
fun ProductoFavoritoEntity.aResumen(tasaEur: Double = 0.0, tasaBob: Double = 0.0): ProductoResumen = ProductoResumen(
    id = id,
    titulo = titulo,
    descripcion = descripcion,
    categoria = categoria,
    precioUsd = precioUsd,
    precioEur = if (tasaEur > 0) precioUsd * tasaEur else 0.0,
    precioBob = if (tasaBob > 0) precioUsd * tasaBob else 0.0,
    rating = rating,
    imagenUrl = imagenUrl
)
