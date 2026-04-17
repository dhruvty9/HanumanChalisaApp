package com.example.hanumanchalisaapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class NaamAdapter(private val list: List<NaamData>) : RecyclerView.Adapter<NaamAdapter.ViewHolder>() {

    // Language track karne ke liye variable
    private var selectedLanguage: String = "English"

    // Language badalne ka function
    fun setLanguage(lang: String) {
        selectedLanguage = lang
        notifyDataSetChanged() // List refresh karne ke liye
    }

    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val tvNum: TextView = v.findViewById(R.id.tvNumber)
        val tvEn: TextView = v.findViewById(R.id.tvEnglishNaam)
        val tvHi: TextView = v.findViewById(R.id.tvHindiNaam)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_naam_card, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = list[position]
        holder.tvNum.text = data.id

        // Language ke hisaab se show/hide logic
        if (selectedLanguage == "Hindi") {
            holder.tvHi.visibility = View.VISIBLE
            holder.tvHi.text = data.hindi
            holder.tvEn.visibility = View.GONE
        } else {
            holder.tvEn.visibility = View.VISIBLE
            holder.tvEn.text = data.english
            holder.tvHi.visibility = View.GONE
        }
    }

    override fun getItemCount(): Int = list.size
}

data class NaamData(val id: String, val english: String, val hindi: String)