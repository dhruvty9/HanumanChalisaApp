package com.example.hanumanchalisaapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RaamNaamOfferAdapter(private var offers: List<RaamNaamOffer>) :
    RecyclerView.Adapter<RaamNaamOfferAdapter.OfferViewHolder>() {

    class OfferViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvOfferText: TextView = view.findViewById(R.id.tvOfferText)
        val tvOfferTime: TextView = view.findViewById(R.id.tvOfferTime)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OfferViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_raam_naam_offer, parent, false)
        return OfferViewHolder(view)
    }

    override fun onBindViewHolder(holder: OfferViewHolder, position: Int) {
        val offer = offers[position]
        holder.tvOfferText.text = offer.text
        holder.tvOfferTime.text = "(${offer.timestamp})"
    }

    override fun getItemCount(): Int = offers.size

    fun updateData(newOffers: List<RaamNaamOffer>) {
        offers = newOffers
        notifyDataSetChanged()
    }
}
