package com.example.flipbox

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AlbumDetalhesActivity : AppCompatActivity() {

    private val myApiKey = BuildConfig.LASTFM_API_KEY //myApiKey recebendo a key através do BuildConfig (puxado do local.properties)

    private lateinit var imgCapaAlbum: ImageView
    private lateinit var txtTituloAlbum: TextView
    private lateinit var txtNomeArtista: TextView
    private lateinit var txtDescricaoAlbum: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_album_detalhes)

        imgCapaAlbum = findViewById(R.id.imgCapaAlbum)
        txtTituloAlbum = findViewById(R.id.txtTituloAlbum)
        txtNomeArtista = findViewById(R.id.txtNomeArtista)
        txtDescricaoAlbum = findViewById(R.id.txtDescricaoAlbum)

        // Recebe o gênero que foi clicado na tela anterior
        val genero = intent.getStringExtra("GENERO_ESCOLHIDO") ?: "rock"

        buscarAlbumAleatorio(genero)
    }

    private fun buscarAlbumAleatorio(genero: String) {
        // 1ª Chamada: Pega os 50 melhores álbuns do gênero
        RetrofitClient.lastFmService.getTopAlbums(genero = genero, apiKey = myApiKey)
            .enqueue(object : Callback<LastFmResposta> {
                override fun onResponse(call: Call<LastFmResposta>, response: Response<LastFmResposta>) {
                    val albuns = response.body()?.albumsContainer?.listaAlbuns
                    if (!albuns.isNullOrEmpty()) {
                        // Sorteia um álbum da lista
                        val albumSorteado = albuns.random()
                        val nomeAlbum = albumSorteado.nomeAlbum
                        val nomeArtista = albumSorteado.artista.nomeArtista

                        // 2ª Chamada: Busca a descrição desse álbum específico
                        buscarDetalhesCompletos(nomeAlbum, nomeArtista)
                    } else {
                        mostrarErro("Nenhum álbum encontrado.")
                    }
                }

                override fun onFailure(call: Call<LastFmResposta>, t: Throwable) {
                    mostrarErro("Erro de conexão: ${t.message}")
                }
            })
    }

    private fun buscarDetalhesCompletos(album: String, artista: String) {
        RetrofitClient.lastFmService.getAlbumInfo(album = album, artista = artista, apiKey = myApiKey)
            .enqueue(object : Callback<AlbumInfoResposta> {
                override fun onResponse(call: Call<AlbumInfoResposta>, response: Response<AlbumInfoResposta>) {
                    val detalhes = response.body()?.album
                    if (detalhes != null) {
                        // Atualiza a tela com as informações do albúm sorteado
                        txtTituloAlbum.text = detalhes.nomeAlbum ?: "Álbum Desconhecido"
                        txtNomeArtista.text = detalhes.nomeArtista ?: "Artista Desconhecido"

                        val descricao = detalhes.wiki?.conteudo ?: detalhes.wiki?.resumo ?: "Sem descrição disponível."
                        txtDescricaoAlbum.text = descricao

                        // Pega a imagem da lista de imagens do Last.FM
                        val linkImagem = detalhes.listaImagens?.lastOrNull { it.urlImagem.isNotEmpty() }?.urlImagem

                        if (!linkImagem.isNullOrEmpty()) {
                            Glide.with(this@AlbumDetalhesActivity)
                                .load(linkImagem)
                                .error(android.R.drawable.ic_menu_report_image) // Coloca um ícone de "?" se der erro
                                .into(imgCapaAlbum)
                        } else {
                            // Se não tiver link nenhum, já coloca o ícone de erro direto
                            imgCapaAlbum.setImageResource(android.R.drawable.ic_menu_report_image)
                        }

                        val imagemParaSalvar = linkImagem ?: ""
                        val nomeParaSalvar = detalhes.nomeAlbum ?: "Álbum Desconhecido"
                        val artistaParaSalvar = detalhes.nomeArtista ?: "Artista Desconhecido"

                        GerenciadorHistorico.salvarAlbum(
                            this@AlbumDetalhesActivity,
                            nomeParaSalvar,
                            artistaParaSalvar,
                            imagemParaSalvar
                        )

                        // Codigo dos botões SPOTIFY e YT
                        val btnSpotify = findViewById<ImageView>(R.id.btnSpotify)
                        val btnYoutube = findViewById<ImageView>(R.id.btnYoutube)

                        val termoBusca = "${detalhes.nomeArtista} ${detalhes.nomeAlbum}"

                        // Traduz nome dos albuns para funcionar nos links (substituindo caracteres que quebram EXP: ç, ã)
                        val termoCodificado = java.net.URLEncoder.encode(termoBusca, "UTF-8")

                        // Configura o clique do Spotify
                        btnSpotify.setOnClickListener {
                            // Esse formato de link força a abertura na pesquisa do Spotify
                            val urlSpotify = "https://open.spotify.com/search/$termoCodificado"
                            val intent = android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(urlSpotify))
                            startActivity(intent)
                        }

                        //Configura o clique do YouTube Music
                        btnYoutube.setOnClickListener {
                            // Esse formato busca no YouTube MUSIC!
                            val urlYoutube = "https://music.youtube.com/search?q=$termoCodificado"
                            val intent = android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(urlYoutube))
                            startActivity(intent)
                        }
                    }
                }

                override fun onFailure(call: Call<AlbumInfoResposta>, t: Throwable) {
                    mostrarErro("Erro ao buscar detalhes: ${t.message}")
                }
            })
    }

    private fun mostrarErro(mensagem: String) {
        txtTituloAlbum.text = "Ops! Algo deu errado :/"
        txtNomeArtista.text = ""
        txtDescricaoAlbum.text = mensagem
    }
}