package com.example.flipbox

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // Endereço base da API do Last.FM
    private const val BASE_URL = "https://ws.audioscrobbler.com/"

    // Cria e configura o construtor de conexões
    val lastFmService: LastFmService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()) // Tradutor de JSON para Kotlin
            .build()
            .create(LastFmService::class.java)
    }
}