package com.example.flipbox

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HistoricoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_historico)

        val recyclerHistorico = findViewById<RecyclerView>(R.id.recyclerHistorico)
        recyclerHistorico.layoutManager = LinearLayoutManager(this)

        val lista = GerenciadorHistorico.obterHistorico(this)
        recyclerHistorico.adapter = HistoricoAdapter(lista)
    }
}