package com.example.safefuel.ui.sensordevice


import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.safefuel.R
import com.example.safefuel.ui.dashboard.DashboardActivity
import com.example.safefuel.ui.history.HistoryActivity
import com.example.safefuel.ui.notifications.Notifications
import com.example.safefuel.ui.usage.UsageActivity
import com.example.safefuel.ui.devices.Devices
import com.example.safefuel.ui.sensor1.Sensor1Activity

class SensordeviceActivity : AppCompatActivity() {

    private lateinit var presenter: SensordevicePresenter
    private lateinit var tvFuelType: TextView
    private lateinit var tvModify: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sensordevice)

        presenter = SensordevicePresenter(this)

        val btnSensorCard = findViewById<LinearLayout>(R.id.btnSensorCard)
        val btnDisconnect = findViewById<ImageButton>(R.id.ivExit)
        val notifIcon = findViewById<ImageButton>(R.id.notificationIcon)

        tvFuelType = findViewById(R.id.tvFuelType)
        tvModify = findViewById(R.id.tvModify)

        val onInfoLoadedHandler: (fuelType: String, modifyText: String) -> Unit = { fuelType, modifyText ->

            tvFuelType.text = fuelType
            tvModify.text = modifyText
        }

        presenter.loadSensorInfo(onInfoLoadedHandler)

        val onSuccessHandler: (message: String) -> Unit = { message ->
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }

        val onNavigateHandler: () -> Unit = {
            startActivity(Intent(this, Devices::class.java))
            finish()
        }

        btnDisconnect.setOnClickListener {
            showDisconnectDialog(onSuccessHandler, onNavigateHandler)
        }

        btnSensorCard.setOnClickListener {
            startActivity(Intent(this, Sensor1Activity::class.java))
        }

        notifIcon.setOnClickListener {
            startActivity(Intent(this, Notifications::class.java))
        }

        findViewById<ImageButton>(R.id.btnDashboard).setOnClickListener {
            startActivity(Intent(this, DashboardActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }

        findViewById<ImageButton>(R.id.btnUsage).setOnClickListener {
            startActivity(Intent(this, UsageActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }

        findViewById<ImageButton>(R.id.btnHistory).setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }
    }

    private fun showDisconnectDialog(onSuccess: (String) -> Unit, onNavigate: () -> Unit) {
        AlertDialog.Builder(this)
            .setTitle("Disconnect Device")
            .setMessage("Are you sure you want to disconnect this device?")
            .setPositiveButton("Yes") { _, _ ->
                presenter.disconnectDevice(onSuccess, onNavigate)
            }
            .setNegativeButton("No") { dialog, _ -> dialog.dismiss() }
            .show()
    }
}