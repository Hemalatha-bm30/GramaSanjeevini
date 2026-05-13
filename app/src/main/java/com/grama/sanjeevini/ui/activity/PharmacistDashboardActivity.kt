package com.grama.sanjeevini.ui.activity

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
import com.grama.sanjeevini.R
import com.grama.sanjeevini.data.repository.GramaSanjeeviniRepository
import com.grama.sanjeevini.ui.adapter.MedicineStockAdapter
import kotlinx.coroutines.launch

class PharmacistDashboardActivity : AppCompatActivity() {

    private lateinit var rvInventory: RecyclerView
    private lateinit var adapter: MedicineStockAdapter
    private val repository = GramaSanjeeviniRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pharmacist_dashboard)

        setupUI()
        setupRecyclerView()
        loadInventory()
    }

    private fun setupUI() {
        // Search Card
        findViewById<MaterialCardView>(R.id.cardSearch).setOnClickListener {
            Toast.makeText(this, "Search feature opening...", Toast.LENGTH_SHORT).show()
        }

        // Emergency Stock Card
        findViewById<MaterialCardView>(R.id.cardEmergency).setOnClickListener {
            Toast.makeText(this, "Opening Emergency Inventory", Toast.LENGTH_SHORT).show()
        }

        // Add Medicine Card
        findViewById<MaterialCardView>(R.id.cardAddMedicine).setOnClickListener {
            openAddMedicine()
        }

        // Expiry Alerts Card
        findViewById<MaterialCardView>(R.id.cardExpiry).setOnClickListener {
            Toast.makeText(this, "Checking expiring medicines", Toast.LENGTH_SHORT).show()
        }

        // Floating Action Button
        findViewById<ExtendedFloatingActionButton>(R.id.fabAddMedicine).setOnClickListener {
            openAddMedicine()
        }
    }

    private fun setupRecyclerView() {
        rvInventory = findViewById(R.id.rvPharmacistInventory)
        adapter = MedicineStockAdapter(emptyList()) { medicine ->
            updateStock(medicine)
        }
        rvInventory.layoutManager = LinearLayoutManager(this)
        rvInventory.adapter = adapter
    }

    private fun loadInventory() {
        lifecycleScope.launch {
            try {
                val medicines = repository.getAllMedicines()
                adapter.updateList(medicines)
            } catch (e: Exception) {
                Toast.makeText(this@PharmacistDashboardActivity, "Error loading inventory", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun openAddMedicine() {
        Toast.makeText(this, "Add Medicine form opening...", Toast.LENGTH_SHORT).show()
    }

    private fun updateStock(medicine: com.grama.sanjeevini.data.model.Medicine) {
        lifecycleScope.launch {
            Toast.makeText(this@PharmacistDashboardActivity, "Updating ${medicine.name}", Toast.LENGTH_SHORT).show()
        }
    }
}
