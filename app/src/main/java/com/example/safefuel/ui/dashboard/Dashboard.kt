package com.example.safefuel.ui.dashboard

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.safefuel.R
import com.example.safefuel.data.repository.AuthRepository
import com.example.safefuel.ui.devices.Devices
import com.example.safefuel.ui.history.HistoryActivity
import com.example.safefuel.ui.notifications.Notifications
import com.example.safefuel.ui.usage.UsageActivity

class DashboardActivity : AppCompatActivity(), DashboardContract.View {

    private lateinit var presenter: DashboardContract.Presenter

    private var tvUsername: TextView? = null
    private var btnSearch: Button? = null
    private var btnUsage: ImageButton? = null
    private var btnHistory: ImageButton? = null
    private var iconNotifications: ImageButton? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        tvUsername = findViewById(R.id.tvUser)
        btnSearch = findViewById(R.id.btnSearch)
        btnUsage = findViewById(R.id.btnUsage)
        btnHistory = findViewById(R.id.btnHistory)
        iconNotifications = findViewById(R.id.iconNotification)

        presenter = DashboardPresenter(AuthRepository(this))
        presenter.attach(this)
        presenter.loadUserInfo()

        btnSearch?.setOnClickListener { presenter.onDevicesClicked() }
        btnUsage?.setOnClickListener { presenter.onUsageClicked() }
        btnHistory?.setOnClickListener { presenter.onHistoryClicked() }
        iconNotifications?.setOnClickListener { presenter.onNotificationsClicked() }
    }

    override fun showUsername(username: String) {
        runOnUiThread {
            tvUsername?.text = "Welcome, $username"
        }
    }

    override val navigateToDevices: () -> Unit = {
        startActivity(Intent(this, Devices::class.java))
    }

    override val navigateToUsage: () -> Unit = {
        startActivity(Intent(this, UsageActivity::class.java))
    }

    override val navigateToHistory: () -> Unit = {
        startActivity(Intent(this, HistoryActivity::class.java))
    }

    override val navigateToNotifications: () -> Unit = {
        startActivity(Intent(this, Notifications::class.java))
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.detach()
    }
}