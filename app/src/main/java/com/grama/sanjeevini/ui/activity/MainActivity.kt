package com.grama.sanjeevini.ui.activity

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.grama.sanjeevini.R
import com.grama.sanjeevini.data.repository.GramaSanjeeviniRepository
import com.grama.sanjeevini.ui.adapter.MedicineSearchAdapter
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var rvMedicines: RecyclerView
    private lateinit var etSearch: EditText
    private lateinit var adapter: MedicineSearchAdapter
    private val repository = GramaSanjeeviniRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvMedicines = findViewById(R.id.rvMedicineSearch)
        etSearch = findViewById(R.id.etSearch)

        setupRecyclerView()
        setupSearch()
        
        loadMedicines("")
    }

    private fun setupRecyclerView() {
        adapter = MedicineSearchAdapter(emptyList()) { medicine ->
            // Handle click
        }
        rvMedicines.layoutManager = LinearLayoutManager(this)
        rvMedicines.adapter = adapter
    }

    private fun setupSearch() {
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                loadMedicines(s.toString().trim())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun loadMedicines(query: String) {
        lifecycleScope.launch {
            val results = if (query.isEmpty()) {
                repository.getAllMedicines()
            } else {
                repository.searchMedicines(query)
            }
            adapter.updateList(results)
        }
    }
}
