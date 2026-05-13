package com.grama.sanjeevini.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.grama.sanjeevini.R
import com.grama.sanjeevini.data.model.Medicine

class MedicineSearchAdapter(
    private var medicines: List<Medicine>,
    private val onItemClick: (Medicine) -> Unit
) : RecyclerView.Adapter<MedicineSearchAdapter.SearchViewHolder>() {

    class SearchViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvMedicineName)
        val tvShop: TextView = view.findViewById(R.id.tvShopName)
        val tvVillage: TextView = view.findViewById(R.id.tvVillageName)
        val tvDistance: TextView = view.findViewById(R.id.tvDistance)
        val tvAvailability: TextView = view.findViewById(R.id.tvAvailability)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SearchViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_medicine_search, parent, false)
        return SearchViewHolder(view)
    }

    override fun onBindViewHolder(holder: SearchViewHolder, position: Int) {
        val medicine = medicines[position]
        holder.tvName.text = medicine.name
        holder.tvShop.text = medicine.shopName
        holder.tvVillage.text = "📍 ${medicine.villageName}"
        holder.tvDistance.text = medicine.distanceInfo
        
        val context = holder.itemView.context
        if (medicine.inStock) {
            holder.tvAvailability.text = context.getString(R.string.in_stock)
            holder.tvAvailability.setTextColor(ContextCompat.getColor(context, android.R.color.holo_green_dark))
        } else {
            holder.tvAvailability.text = context.getString(R.string.out_of_stock)
            holder.tvAvailability.setTextColor(ContextCompat.getColor(context, android.R.color.holo_red_dark))
        }
        
        holder.itemView.setOnClickListener { onItemClick(medicine) }
    }

    override fun getItemCount() = medicines.size

    fun updateList(newList: List<Medicine>) {
        medicines = newList
        notifyDataSetChanged()
    }
}
