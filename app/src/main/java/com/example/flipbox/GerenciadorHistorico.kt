package com.example.flipbox

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class HistoricoItem(
    val dataRequisicao: String,
    val nomeAlbum: String,
    val artista: String,
    val urlImagem: String
)

object GerenciadorHistorico {
    private const val PREFS_NAME = "historico_prefs"
    private const val KEY_HISTORICO = "historico_lista"

    fun salvarAlbum(context: Context, nome: String, artista: String, urlImagem: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val gson = Gson()

        val listaAtual = obterHistorico(context).toMutableList()
        val formatoData = SimpleDateFormat("dd, MMM", Locale("en", "US"))
        val dataAtual = formatoData.format(Date())
        val novoItem = HistoricoItem(dataAtual, nome, artista, urlImagem)

        listaAtual.add(0, novoItem)

        val jsonAtualizado = gson.toJson(listaAtual)
        prefs.edit().putString(KEY_HISTORICO, jsonAtualizado).apply()
    }

    fun obterHistorico(context: Context): List<HistoricoItem> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_HISTORICO, null)
        val type = object : TypeToken<List<HistoricoItem>>() {}.type

        return if (json != null) Gson().fromJson(json, type) else emptyList()
    }
}