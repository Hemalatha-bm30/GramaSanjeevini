package com.example.gramasanjeevini.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.gramasanjeevini.R
import com.example.gramasanjeevini.data.Medicine
import com.example.gramasanjeevini.adapter.MedicineSearchAdapter

class SearchActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MedicineSearchAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        recyclerView = findViewById(R.id.recyclerMedicines)

        // Dummy Data
        val medicineList = listOf(

            Medicine(
                "Paracetamol",
                "Sri Lakshmi Medical",
                "Kolar",
                "2 km",
                true
            ),

            Medicine(
                "Insulin",
                "Apollo Pharmacy",
                "Bangalore",
                "5 km",
                true
            ),

            Medicine(
                "Dolo 650",
                "HealthCare Medical",
                "Malur",
                "3 km",
                false
            )
        )

        adapter = MedicineSearchAdapter(medicineList)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }
}