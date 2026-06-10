package com.example.flipbox

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface LastFmService {

    // Fazemos um pedido do tipo GET para o caminho base da API
    @GET("2.0/")
    fun getTopAlbums(
        @Query("method") metodo: String = "tag.getTopAlbums",
        @Query("tag") genero: String,            // O género musical (ex: rock, rap, pop etc)
        @Query("api_key") apiKey: String,        // A Chave da API do Last.FM
        @Query("format") formato: String = "json" // Queremos a resposta em formato JSON
    ): Call<LastFmResposta>

    // Método para buscar os detalhes profundos de um álbum específico
    @GET("2.0/")
    fun getAlbumInfo(
        @Query("method") metodo: String = "album.getInfo",
        @Query("artist") artista: String,
        @Query("album") album: String,
        @Query("api_key") apiKey: String,
        @Query("format") formato: String = "json"
    ): Call<AlbumInfoResposta>
}