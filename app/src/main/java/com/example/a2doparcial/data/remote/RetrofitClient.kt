package com.example.a2doparcial.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Singleton que provee las instancias de Retrofit configuradas para cada API base.
 */
object RetrofitClient {

    private const val DUMMY_JSON_BASE_URL = "https://dummyjson.com/"
    private const val FRANKFURTER_BASE_URL = "https://api.frankfurter.dev/"
    private const val JSON_PLACEHOLDER_BASE_URL = "https://jsonplaceholder.typicode.com/"

    private val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BASIC
            })
            .build()
    }

    val dummyJsonApi: DummyJsonApi by lazy {
        Retrofit.Builder()
            .baseUrl(DUMMY_JSON_BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(DummyJsonApi::class.java)
    }

    val frankfurterApi: FrankfurterApi by lazy {
        Retrofit.Builder()
            .baseUrl(FRANKFURTER_BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FrankfurterApi::class.java)
    }

    val jsonPlaceholderApi: JsonPlaceholderApi by lazy {
        Retrofit.Builder()
            .baseUrl(JSON_PLACEHOLDER_BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(JsonPlaceholderApi::class.java)
    }
}
