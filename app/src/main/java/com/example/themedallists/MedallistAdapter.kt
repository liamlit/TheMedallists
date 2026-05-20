package com.example.themedallists

import android.graphics.Color
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.themedallists.databinding.ItemMedallistBinding

class MedallistAdapter(
    private val medallist: List<MedallistItem>,
    private val clickListener: (MedallistItem) -> Unit
) : RecyclerView.Adapter<MedallistAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemMedallistBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMedallistBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return medallist.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = medallist[position]

        holder.binding.tvAthleteName.text = item.name
        holder.binding.tvSubtitle.text = item.country + " · " + item.sport
        holder.binding.tvMedalCount.text = "🥇 " + item.gold + "   🥈 " + item.silver + "   🥉 " + item.bronze + "   (" + item.getTotal() + " total)"

        // change colour and icon based on how many gold medals they have
        // 5+ gold = gold tier, 2-4 = silver tier, 0-1 = bronze tier
        if (item.gold >= 5) {
            holder.binding.root.setCardBackgroundColor(Color.parseColor("#FFF8E1"))
            holder.binding.ivMedalIcon.setImageResource(R.drawable.circle_gold)
        } else if (item.gold >= 2) {
            holder.binding.root.setCardBackgroundColor(Color.parseColor("#FAFAFA"))
            holder.binding.ivMedalIcon.setImageResource(R.drawable.circle_silver)
        } else {
            holder.binding.root.setCardBackgroundColor(Color.parseColor("#FBE9E7"))
            holder.binding.ivMedalIcon.setImageResource(R.drawable.circle_bronze)
        }

        Log.d("MedallistAdapter", "binding: " + item.name + " at position " + position)

        holder.binding.root.setOnClickListener {
            clickListener(item)
        }
    }
}
