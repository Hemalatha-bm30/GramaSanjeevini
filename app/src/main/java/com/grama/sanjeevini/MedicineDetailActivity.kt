package com.grama.sanjeevini

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MedicineDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_medicine_detail)

        val toolbar = findViewById<Toolbar>(R.id.detailToolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = ""
        toolbar.setNavigationOnClickListener { 
            onBackPressedDispatcher.onBackPressed()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Get data from Search results
        val name = intent.getStringExtra("MED_NAME") ?: "Medicine"
        val shop = intent.getStringExtra("SHOP_NAME") ?: "Local Pharmacy"
        val distance = intent.getStringExtra("DISTANCE") ?: "Nearby"

        findViewById<TextView>(R.id.tvDetailName).text = name
        findViewById<TextView>(R.id.tvDetailShopName).text = shop
        findViewById<TextView>(R.id.tvDetailLocation).text = "$shop — $distance"

        findViewById<Button>(R.id.btnCallPharmacist).setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            // In a real app, use shop's actual phone number from DB
            intent.data = Uri.parse("tel:9123456789")
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnGetDirections).setOnClickListener {
            val gmmIntentUri = Uri.parse("geo:0,0?q=$shop+$distance")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")
            startActivity(mapIntent)
        }
    }
}
