package com.example.safefuel

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class UsageActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_usage)

        val btnDashboard = findViewById<ImageButton>(R.id.btnDashboard)
        val btnUsage = findViewById<ImageButton>(R.id.btnUsage)
        val btnHistory = findViewById<ImageButton>(R.id.btnHistory)

        val ivNotification = findViewById<ImageView>(R.id.ivNotification)

        btnDashboard.setOnClickListener {
            startActivity(Intent(this, Dashboard::class.java))
            finish()
        }

        btnUsage.setOnClickListener {
        }

        btnHistory.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
            finish()
        }

        ivNotification.setOnClickListener {
        }
    }
}
