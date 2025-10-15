package com.example.safefuel

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HistoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val navDashboard = findViewById<ImageView>(R.id.btnDashboard)
        val navUsage = findViewById<ImageView>(R.id.btnUsage)
        val navHistory = findViewById<ImageView>(R.id.btnHistory)
        val notif = findViewById<ImageView>(R.id.ivNotification)

        notif.setOnClickListener {
            Toast.makeText(this, "No new notifications", Toast.LENGTH_SHORT).show()
        }

        navDashboard.setOnClickListener {
            val intent = Intent(this, Dashboard::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
        }

        navUsage.setOnClickListener {
            val intent = Intent(this, UsageActivity::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
        }

        navHistory.setOnClickListener {
            // Already on HistoryActivity, so do nothing
        }
    }
}
