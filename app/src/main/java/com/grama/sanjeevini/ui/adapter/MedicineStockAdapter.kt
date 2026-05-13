package com.grama.sanjeevini.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.grama.sanjeevini.R
import com.grama.sanjeevini.data.model.Medicine

class MedicineStockAdapter(
    private var medicines: List<Medicine>,
    private val onUpdateClick: (Medicine) -> Unit
) : RecyclerView.Adapter<MedicineStockAdapter.StockViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StockViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_medicine_stock, parent, false)
        return StockViewHolder(view)
    }

    override fun onBindViewHolder(holder: StockViewHolder, position: Int) {
        val medicine = medicines[position]
        holder.tvName.text = medicine.name
        holder.tvQty.text = "Qty: ${medicine.quantity} units"
        holder.btnUpdate.setOnClickListener { onUpdateClick(medicine) }
    }

    override fun getItemCount() = medicines.size

    fun updateList(newList: List<Medicine>) {
        medicines = newList
        notifyDataSetChanged()
    }

    class StockViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvStockName)
        val tvQty: TextView = view.findViewById(R.id.tvStockQty)
        val btnUpdate: Button = view.findViewById(R.id.btnUpdateStock)
    }
}
