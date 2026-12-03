package com.example.a2doparcial.data.remote

/**
 * DTO para la respuesta de JSONPlaceholder: GET /posts o GET /posts/{id}
 */
data class PostDto(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String
)
