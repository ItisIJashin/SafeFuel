package com.example.safefuel.ui.history

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.example.safefuel.R
import com.example.safefuel.ui.usage.UsageActivity
import com.example.safefuel.ui.dashboard.DashboardActivity
import com.example.safefuel.ui.notifications.Notifications

class HistoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val navDashboard = findViewById<ImageView>(R.id.btnDashboard)
        val navUsage = findViewById<ImageView>(R.id.btnUsage)
        val navHistory = findViewById<ImageView>(R.id.btnHistory)
        val notif = findViewById<ImageView>(R.id.ivNotification)

        notif.setOnClickListener {
            startActivity(Intent(this, Notifications::class.java))
        }

        navDashboard.setOnClickListener {
            val intent = Intent(this, DashboardActivity::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
        }

        navUsage.setOnClickListener {
            val intent = Intent(this, UsageActivity::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
        }

        navHistory.setOnClickListener {
        }
    }
}
