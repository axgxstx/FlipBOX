package com.example.flipbox

import com.google.gson.annotations.SerializedName

data class LastFmResposta(
    @SerializedName("albums") val albumsContainer: AlbumsContainer?
)

data class AlbumsContainer(
    @SerializedName("album") val listaAlbuns: List<AlbumFm>?
)

data class AlbumFm(
    @SerializedName("name") val nomeAlbum: String,
    @SerializedName("artist") val artista: ArtistaFm,
    @SerializedName("image") val listaImagens: List<ImagemFm>?
)

data class ArtistaFm(
    @SerializedName("name") val nomeArtista: String
)

//Last.FM envia uma lista de imagens em vários tamanhos (small, medium, large, mega)
data class ImagemFm(
    @SerializedName("#text") val urlImagem: String, // O link real da imagem fica nessa tag esquisita "#text"
    @SerializedName("size") val tamanho: String     // O tamanho da imagem (ex: "large", "extralarge")
)

// Classes para a busca específica de um álbum (com descrição) ---
data class AlbumInfoResposta(
    @SerializedName("album") val album: AlbumDetalhesFm?
)

data class AlbumDetalhesFm(
    @SerializedName("name") val nomeAlbum: String?,
    @SerializedName("artist") val nomeArtista: String?, // Aqui o Last.FM manda como texto direto
    @SerializedName("image") val listaImagens: List<ImagemFm>?,
    @SerializedName("wiki") val wiki: WikiFm?
)

data class WikiFm(
    @SerializedName("content") val conteudo: String?, // O texto completo da descrição
    @SerializedName("summary") val resumo: String?
)