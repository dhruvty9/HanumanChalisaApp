package com.example.hanumanchalisaapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class NaamAdapter(private val list: List<NaamData>) : RecyclerView.Adapter<NaamAdapter.ViewHolder>() {

    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val tvNum: TextView = v.findViewById(R.id.tvNumber)
        val tvEn: TextView = v.findViewById(R.id.tvEnglishNaam)
        val tvHi: TextView = v.findViewById(R.id.tvHindiNaam)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // SABSE ZAROORI LINE: Yahan 'parent' aur 'false' hona hi chahiye
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_naam_card, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = list[position]
        holder.tvNum.text = data.id
        holder.tvEn.text = data.english
        holder.tvHi.text = data.hindi
    }

    override fun getItemCount(): Int = list.size
}

// Ye data class isi file ke niche rakhein
data class NaamData(val id: String, val english: String, val hindi: String)