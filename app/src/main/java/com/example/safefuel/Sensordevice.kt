package com.example.safefuel

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class SensordeviceActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sensordevice)

        val btnSensorCard = findViewById<LinearLayout>(R.id.btnSensorCard)
        val tvFuelType = findViewById<TextView>(R.id.tvFuelType)
        val tvModify = findViewById<TextView>(R.id.tvModify)
        val btnDisconnect = findViewById<ImageButton>(R.id.ivExit)
        val notifIcon = findViewById<ImageView>(R.id.notificationIcon)

        updateSensorInfo(tvFuelType, tvModify)

        btnSensorCard.setOnClickListener {
            val intent = Intent(this, Sensor1Activity::class.java)
            startActivity(intent)
        }

        btnDisconnect.setOnClickListener {
            showDisconnectDialog()
        }

        notifIcon.setOnClickListener {
            Toast.makeText(this, "No new notifications", Toast.LENGTH_SHORT).show()
        }

        val btnDashboard = findViewById<ImageButton>(R.id.btnDashboard)
        val btnUsage = findViewById<ImageButton>(R.id.btnUsage)
        val btnHistory = findViewById<ImageButton>(R.id.btnHistory)

        btnDashboard.setOnClickListener {
            val intent = Intent(this, Dashboard::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
            finish()
        }

        btnUsage.setOnClickListener {
            val intent = Intent(this, UsageActivity::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
            finish()
        }

        btnHistory.setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        val tvFuelType = findViewById<TextView>(R.id.tvFuelType)
        val tvModify = findViewById<TextView>(R.id.tvModify)
        updateSensorInfo(tvFuelType, tvModify)
    }

    private fun updateSensorInfo(tvFuelType: TextView, tvModify: TextView) {
        val sharedPref = getSharedPreferences("SensorPrefs", Context.MODE_PRIVATE)
        val savedFuelType = sharedPref.getString("fuelType", "LPG")
        val savedLocation = sharedPref.getString("location", "")
        val savedVolume = sharedPref.getString("volume", "")

        tvFuelType.text = savedFuelType
        if (!savedLocation.isNullOrEmpty() || !savedVolume.isNullOrEmpty()) {
            tvModify.text = "Updated: $savedLocation | Volume: $savedVolume"
        } else {
            tvModify.text = "(Please modify)"
        }
    }

    private fun showDisconnectDialog() {
        AlertDialog.Builder(this)
            .setTitle("Disconnect Device")
            .setMessage("Are you sure you want to disconnect this device?")
            .setPositiveButton("Yes") { _, _ ->
                startActivity(Intent(this, Devices::class.java))
                Toast.makeText(this, "Disconnected", Toast.LENGTH_SHORT).show()
                finish()
            }
            .setNegativeButton("No") { dialog, _ -> dialog.dismiss() }
            .show()
    }
}
