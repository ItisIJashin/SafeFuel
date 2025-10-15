package com.example.safefuel

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Devices : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_devices)

        // Sensor Button
        val btnSensor1 = findViewById<Button>(R.id.btnSensor1)
        btnSensor1.setOnClickListener {
            val intent = Intent(this, SensordeviceActivity::class.java)
            startActivity(intent)
        }

        // Notification Icon
        val notifIcon = findViewById<ImageView>(R.id.notificationIcon)
        notifIcon.setOnClickListener {
            Toast.makeText(this, "No new notifications", Toast.LENGTH_SHORT).show()
        }

        // Bottom Navigation
        val btnDashboard = findViewById<ImageButton>(R.id.btnDashboard)
        val btnUsage = findViewById<ImageButton>(R.id.btnUsage)
        val btnHistory = findViewById<ImageButton>(R.id.btnHistory)

        btnDashboard.setOnClickListener {
            startActivity(Intent(this, Dashboard::class.java))
            overridePendingTransition(0, 0)
        }

        btnUsage.setOnClickListener {
            startActivity(Intent(this, UsageActivity::class.java))
            overridePendingTransition(0, 0)
        }

        btnHistory.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
            overridePendingTransition(0, 0)
        }
    }
}
