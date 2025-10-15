package com.example.safefuel

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class Dashboard : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val searchButton = findViewById<Button>(R.id.btnSearch)
        searchButton.setOnClickListener {
            val intent = Intent(this, Devices::class.java)
            startActivity(intent)
        }

        val btnDashboard = findViewById<ImageButton>(R.id.btnDashboard)
        val btnUsage = findViewById<ImageButton>(R.id.btnUsage)
        val btnHistory = findViewById<ImageButton>(R.id.btnHistory)

        btnDashboard.setOnClickListener {
        }

        btnUsage.setOnClickListener {
            val intent = Intent(this, UsageActivity::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
        }

        btnHistory.setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
        }
    }
}
