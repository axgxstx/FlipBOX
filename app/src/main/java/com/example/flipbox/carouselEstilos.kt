package com.example.flipbox

import android.os.Bundle
import android.content.Intent
import android.widget.ImageButton
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2

data class GeneroMusical(
    val imagemResId: Int, // O ID do arquivo na pasta drawable (ex: R.drawable.rap)
    val nome: String      // O texto que vai aparecer no TextView
)

class carouselEstilos : AppCompatActivity() {

    // Sua lista oficial (substitua os R.drawable pelas suas imagens reais)
    private val listaGeneros = listOf(
        GeneroMusical(R.drawable.gender_2, "Rock"), // Placeholder
        GeneroMusical(R.drawable.gender_5, "Rap"), // Placeholder
        GeneroMusical(R.drawable.gender_4, "Funk"), // Placeholder
        GeneroMusical(R.drawable.gender_6, "Pagode"),
        GeneroMusical(R.drawable.gender_3, "Country"),
        GeneroMusical(R.drawable.gender_8, "Reggaeton"),
        GeneroMusical(R.drawable.gender_7, "Pop"),
        GeneroMusical(R.drawable.gender_9, "Samba"),
        GeneroMusical(R.drawable.gender_10, "Trap")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_carousel_estilos)

        val viewPager = findViewById<ViewPager2>(R.id.viewPager)
        val btnEsquerda = findViewById<ImageButton>(R.id.btnEsquerda)
        val btnDireita = findViewById<ImageButton>(R.id.btnDireita)
        val txtNomeGenero = findViewById<TextView>(R.id.txtNomeGenero)

        // 1. Configura o Adapter
        viewPager.adapter = CarouselAdapter(listaGeneros)

        // 2. Joga a posição inicial para o "meio" do número infinito
        // Assim o usuário pode rolar para a esquerda imediatamente sem travar no zero
        val posInicial = (Int.MAX_VALUE / 2) - ((Int.MAX_VALUE / 2) % listaGeneros.size)
        viewPager.setCurrentItem(posInicial, false)

        val generoInicial = listaGeneros[posInicial % listaGeneros.size]
        txtNomeGenero.text = generoInicial.nome

        // 3. Ações dos botões laterais
        btnEsquerda.setOnClickListener {
            viewPager.currentItem = viewPager.currentItem - 1
        }

        btnDireita.setOnClickListener {
            viewPager.currentItem = viewPager.currentItem + 1
        }

        // 4. Mudar o TextView quando a imagem mudar (arrastando ou clicando)
        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                val posicaoReal = position % listaGeneros.size
                txtNomeGenero.text = listaGeneros[posicaoReal].nome
            }
        })

        val btnGerarAlbum = findViewById<Button>(R.id.btnGerarAlbum)

        btnGerarAlbum.setOnClickListener {
            // Descobre em qual tela o carrossel parou
            val posicaoAtual = viewPager.currentItem
            val posicaoReal = posicaoAtual % listaGeneros.size
            val generoAtualText = listaGeneros[posicaoReal].nome

            var tagParaBuscar = generoAtualText.lowercase()
            if (tagParaBuscar == "funk") {
                tagParaBuscar = "funk carioca" // Traduz para o Last.FM entender o funk brasileiro
            }

            // Cria a Intent para abrir a terceira tela
            val intent = Intent(this, AlbumDetalhesActivity::class.java)

            // Agora enviamos a tag traduzida em vez do nome da tela
            intent.putExtra("GENERO_ESCOLHIDO", tagParaBuscar)

            startActivity(intent)
        }

        val botaoBack = findViewById<Button>(R.id.btnBack)

        botaoBack.setOnClickListener {
            finish()
        }
    }
}