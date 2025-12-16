package com.example.safefuel.ui.usage

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.safefuel.R
import com.example.safefuel.data.repository.AuthRepository
import com.example.safefuel.ui.dashboard.DashboardActivity
import com.example.safefuel.ui.history.HistoryActivity
import com.example.safefuel.ui.notifications.Notifications

class UsageActivity : AppCompatActivity() {

    private val presenter: UsageContract.Presenter by lazy {
        UsagePresenter(AuthRepository(this))
    }

    private lateinit var usageDataContainer: LinearLayout
    private lateinit var emptyStateView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_usage)

        val btnDashboard = findViewById<ImageButton>(R.id.btnDashboard)
        val btnUsage = findViewById<ImageButton>(R.id.btnUsage)
        val btnHistory = findViewById<ImageButton>(R.id.btnHistory)
        val notificationIcon = findViewById<ImageButton>(R.id.notificationIcon)

        usageDataContainer = findViewById(R.id.usage_data_container)
        emptyStateView = findViewById(R.id.tvEmptyState)

        val onSuccessHandler: (List<Map<String, Any>>) -> Unit = { list ->
            emptyStateView.visibility = View.GONE
            usageDataContainer.visibility = View.VISIBLE

            Toast.makeText(this, "Loaded ${list.size} usage records.", Toast.LENGTH_SHORT).show()
        }

        val onEmptyHandler: () -> Unit = {
            usageDataContainer.visibility = View.GONE
            emptyStateView.visibility = View.VISIBLE
            Toast.makeText(this, "No usage data found.", Toast.LENGTH_SHORT).show()
        }

        presenter.loadUsage(
            onSuccess = onSuccessHandler,
            onEmpty = onEmptyHandler
        )

        btnDashboard.setOnClickListener {
            startActivity(Intent(this, DashboardActivity::class.java))
            finish()
        }

        btnUsage.setOnClickListener {
        }

        btnHistory.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
            finish()
        }

        notificationIcon.setOnClickListener {
            startActivity(Intent(this, Notifications::class.java))
        }
    }
}