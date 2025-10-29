package com.example.elsol

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.RecyclerView

class SolarAdapter(private val solarList: MutableList<SolarItem>) :
    RecyclerView.Adapter<SolarAdapter.SolarViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int):
            SolarViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_solar, parent, false)
        return SolarViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: SolarViewHolder, position: Int) {
        val solarItem = solarList[position]
        holder.imageViewSolar.setImageResource(solarItem.imageResId)
        val toolbar = holder.itemView.findViewById<Toolbar>(R.id.toolbarSolar)
        toolbar.title = solarItem.name
        toolbar.inflateMenu(R.menu.menu_solar_item)
        toolbar.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_copy -> {
                    val originalItem = solarList[position]
                    val copiedItem = SolarItem("${originalItem.name} (Copia)",
                        originalItem.imageResId)
                    solarList.add(position + 1, copiedItem)
                    notifyItemInserted(position + 1)
                    true
                }
                R.id.action_delete -> {
                    solarList.removeAt(position)
                    notifyItemRemoved(position)
                    true
                }
                else -> false
            }
        }
    }

    override fun getItemCount() = solarList.size

    class SolarViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageViewSolar: ImageView = itemView.findViewById(R.id.imageViewSolar)
    }
}