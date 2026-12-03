package com.example.a2doparcial.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Interfaz Retrofit para API JSONPlaceholder (https://jsonplaceholder.typicode.com/posts)
 */
interface JsonPlaceholderApi {

    @GET("posts")
    suspend fun obtenerPosts(
        @Query("_limit") limite: Int = 20
    ): List<PostDto>

    @GET("posts/{id}")
    suspend fun obtenerPostPorId(
        @Path("id") id: Int
    ): PostDto
}
