package com.example.safefuel.ui.devices

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.safefuel.R
import com.example.safefuel.data.repository.AuthRepository
import com.example.safefuel.ui.dashboard.DashboardActivity
import com.example.safefuel.ui.history.HistoryActivity
import com.example.safefuel.ui.notifications.Notifications
import com.example.safefuel.ui.sensordevice.SensordeviceActivity
import com.example.safefuel.ui.usage.UsageActivity

class Devices : AppCompatActivity(), DevicesContract.View {


    private val presenter: DevicesContract.Presenter by lazy {
        DevicesPresenter(AuthRepository(this))
    }

    private lateinit var layout: LinearLayout
    private lateinit var txtEmpty: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_devices)

        val notifIcon = findViewById<ImageButton>(R.id.notificationIcon)
        val btnDashboard = findViewById<ImageButton>(R.id.btnDashboard)
        val btnUsage = findViewById<ImageButton>(R.id.btnUsage)
        val btnHistory = findViewById<ImageButton>(R.id.btnHistory)

        layout = findViewById(R.id.devicesContainer)

        txtEmpty = TextView(this).apply {
            text = "No devices found"
            textSize = 16f
            setTextColor(getColor(android.R.color.darker_gray))
        }

        layout.addView(txtEmpty)


        notifIcon.setOnClickListener {
            presenter.onNotificationsClicked()
        }
        btnDashboard.setOnClickListener {
            presenter.onDashboardClicked()
        }
        btnUsage.setOnClickListener {
            presenter.onUsageClicked()
        }
        btnHistory.setOnClickListener {
            presenter.onHistoryClicked()
        }


        presenter.attach(this)
        presenter.loadDevices()
    }

    override fun showDevices(devices: List<String>) {
        txtEmpty.visibility = View.GONE
        layout.removeAllViews()
        devices.forEach { name ->
            val button = Button(this).apply {
                text = name
                textSize = 18f
                setPadding(16, 16, 16, 16)
                setBackgroundColor(getColor(android.R.color.darker_gray))
                setOnClickListener {
                    presenter.onDeviceClicked(name)
                }
            }
            layout.addView(button)
        }
    }

    override fun showEmptyState() {
        layout.removeAllViews()
        layout.addView(txtEmpty.apply { visibility = View.VISIBLE })
    }

    override fun navigateToDashboard() {
        startActivity(Intent(this, DashboardActivity::class.java))
        overridePendingTransition(0, 0)
    }

    override fun navigateToUsage() {
        startActivity(Intent(this, UsageActivity::class.java))
        overridePendingTransition(0, 0)
    }

    override fun navigateToHistory() {
        startActivity(Intent(this, HistoryActivity::class.java))
        overridePendingTransition(0, 0)
    }

    override fun navigateToNotifications() {
        startActivity(Intent(this, Notifications::class.java))
    }

    override fun navigateToSensorDevice() {
        startActivity(Intent(this, SensordeviceActivity::class.java))
    }

    override fun onDestroy() {
        presenter.detach()
        super.onDestroy()
    }


}