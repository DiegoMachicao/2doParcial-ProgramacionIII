package com.example.a2doparcial.util

/**
 * Encapsula el resultado de una operación que puede fallar (por ejemplo, llamadas a la API o DB).
 * Los repositorios devuelven [Exito] o [Error], evitando que las excepciones se propaguen sin control.
 */
sealed class Resultado<out T> {
    data class Exito<out T>(val datos: T) : Resultado<T>()
    data class Error(val mensaje: String) : Resultado<Nothing>()
}
