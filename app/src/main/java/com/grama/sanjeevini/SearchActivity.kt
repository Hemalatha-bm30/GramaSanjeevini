package com.grama.sanjeevini

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip
import com.grama.sanjeevini.data.model.Medicine
import com.grama.sanjeevini.data.repository.GramaSanjeeviniRepository
import com.grama.sanjeevini.ui.adapter.MedicineSearchAdapter
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SearchActivity : AppCompatActivity() {

    private lateinit var rvResults: RecyclerView
    private lateinit var etSearch: EditText
    private lateinit var btnBack: ImageButton
    private lateinit var chipCount: Chip
    private lateinit var adapter: MedicineSearchAdapter
    
    private val repository = GramaSanjeeviniRepository()
    private var searchJob: Job? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        initViews()
        setupRecyclerView()
        setupListeners()
        
        // Initial load with dummy data
        loadDummyData()
    }

    private fun initViews() {
        rvResults = findViewById(R.id.rvMedicineResults)
        etSearch = findViewById(R.id.etSearchMedicine)
        btnBack = findViewById(R.id.btnBack)
        chipCount = findViewById(R.id.chipResultCount)
    }

    private fun setupRecyclerView() {
        // Initialize adapter with click listener
        adapter = MedicineSearchAdapter(emptyList()) { medicine ->
            // Navigate to Details Screen
            val intent = Intent(this, MedicineDetailActivity::class.java).apply {
                putExtra("MED_NAME", medicine.name)
                putExtra("SHOP_NAME", medicine.shopName)
                putExtra("DISTANCE", medicine.distanceInfo)
            }
            startActivity(intent)
        }
        rvResults.layoutManager = LinearLayoutManager(this)
        rvResults.adapter = adapter
    }

    private fun setupListeners() {
        btnBack.setOnClickListener { finish() }

        // Search with Debounce (300ms) - only searches after user stops typing
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                searchJob?.cancel()
                searchJob = lifecycleScope.launch {
                    delay(300) 
                    performSearch(s.toString())
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        findViewById<ImageButton>(R.id.btnVoiceSearch).setOnClickListener {
            Toast.makeText(this, "Voice Search coming soon", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadDummyData() {
        val dummyList = listOf(
            Medicine(name = "Paracetamol 500mg", shopName = "Sri Rama Medicals", villageName = "Village A", distanceInfo = "1.2 km", inStock = true),
            Medicine(name = "Dolo 650", shopName = "Grama Pharmacy", villageName = "Village B", distanceInfo = "2.5 km", inStock = true),
            Medicine(name = "Insulin", shopName = "Rural Health Center", villageName = "Village A", distanceInfo = "0.8 km", inStock = false)
        )
        adapter.updateList(dummyList)
        chipCount.visibility = View.VISIBLE
        chipCount.text = "Showing ${dummyList.size} items"
    }

    private fun performSearch(query: String) {
        if (query.isBlank()) {
            loadDummyData()
            return
        }

        lifecycleScope.launch {
            try {
                val results = repository.searchMedicines(query)
                adapter.updateList(results)
                
                if (results.isNotEmpty()) {
                    chipCount.visibility = View.VISIBLE
                    chipCount.text = getString(R.string.found_stores_format, results.size)
                } else {
                    chipCount.visibility = View.GONE
                }
                
            } catch (e: Exception) {
                Toast.makeText(this@SearchActivity, "Search failed", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
