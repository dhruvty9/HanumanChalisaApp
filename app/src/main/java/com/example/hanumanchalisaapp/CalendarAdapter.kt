package com.example.hanumanchalisaapp

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.compose.ui.semantics.text
import androidx.recyclerview.widget.RecyclerView
import com.example.hanumanchalisaapp.databinding.ItemCalendarDayBinding

class CalendarAdapter(
    private val days: List<String>,
    private val tithis: List<String>,
    private val todayDate: Int = -1
) : RecyclerView.Adapter<CalendarAdapter.CalendarViewHolder>() {

    inner class CalendarViewHolder(val binding: ItemCalendarDayBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CalendarViewHolder {
        val binding = ItemCalendarDayBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CalendarViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CalendarViewHolder, position: Int) {
        val day = days[position]
        holder.binding.tvDayNumber.text = day

        if (day.isNotEmpty() && tithis.isNotEmpty()) { // tithis.isNotEmpty() check zaroori hai
            holder.binding.tvTithiName.text = tithis[position %tithis.size]
                    // Check if it's Today
            if (day.toIntOrNull() == todayDate) {
                // Sirf Date ke peeche circle lagao
                holder.binding.dateHighlight.setBackgroundResource(R.drawable.today_date_bg)

                // Text color badlo (Orange pe white achha dikhta hai)
                holder.binding.tvDayNumber.setTextColor(Color.WHITE)
                // Tithi ka color waisa hi rehne do ya thoda highlight kar do
                holder.binding.tvTithiName.setTextColor(Color.parseColor("#E64A19"))
            } else {
                // Normal days
                holder.binding.dateHighlight.setBackgroundColor(Color.TRANSPARENT)
                holder.binding.tvDayNumber.setTextColor(Color.BLACK)
                holder.binding.tvTithiName.setTextColor(Color.GRAY)
            }
        } else {
            // Empty boxes logic
            holder.binding.tvDayNumber.text = ""
            holder.binding.tvTithiName.text = ""
            holder.binding.dateHighlight.setBackgroundColor(Color.TRANSPARENT)
        }
    }

    override fun getItemCount(): Int = days.size
}