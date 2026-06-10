package com.example.flipbox

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class HistoricoAdapter(private val historicoLista: List<HistoricoItem>) :
    RecyclerView.Adapter<HistoricoAdapter.HistoricoViewHolder>() {

    class HistoricoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtData = view.findViewById<TextView>(R.id.txtDataHistorico)
        val imgCapa = view.findViewById<ImageView>(R.id.imgCapaHistorico)
        val txtNomeAlbum = view.findViewById<TextView>(R.id.txtNomeAlbumHistorico)
        val txtArtista = view.findViewById<TextView>(R.id.txtArtistaHistorico)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoricoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_historico, parent, false)
        return HistoricoViewHolder(view)
    }

    override fun onBindViewHolder(holder: HistoricoViewHolder, position: Int) {
        val item = historicoLista[position]
        holder.txtData.text = item.dataRequisicao
        holder.txtNomeAlbum.text = item.nomeAlbum
        holder.txtArtista.text = item.artista

        if (item.urlImagem.isNotEmpty()) {
            Glide.with(holder.itemView.context)
                .load(item.urlImagem)
                .error(android.R.drawable.ic_menu_report_image)
                .into(holder.imgCapa)
        } else {
            holder.imgCapa.setImageResource(android.R.drawable.ic_menu_report_image)
        }
    }

    override fun getItemCount(): Int = historicoLista.size
}