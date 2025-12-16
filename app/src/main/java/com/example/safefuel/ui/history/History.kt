package com.example.safefuel.ui.history

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.safefuel.R
import com.example.safefuel.data.repository.AuthRepository
import com.example.safefuel.ui.usage.UsageActivity
import com.example.safefuel.ui.dashboard.DashboardActivity
import com.example.safefuel.ui.notifications.Notifications

class HistoryActivity : AppCompatActivity() {

    private val presenter: HistoryContract.Presenter by lazy {
        HistoryPresenter(AuthRepository(this))
    }

    private lateinit var historyContainer: View
    private lateinit var emptyStateView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val navDashboard = findViewById<ImageView>(R.id.btnDashboard)
        val navUsage = findViewById<ImageView>(R.id.btnUsage)
        val notif = findViewById<ImageView>(R.id.ivNotification)
        historyContainer = findViewById(R.id.history_list_container)
        emptyStateView = findViewById(R.id.tvEmptyState)

        notif.setOnClickListener {
            startActivity(Intent(this, Notifications::class.java))
        }
        navDashboard.setOnClickListener {
            startActivity(Intent(this, DashboardActivity::class.java))
            overridePendingTransition(0, 0)
        }
        navUsage.setOnClickListener {
            startActivity(Intent(this, UsageActivity::class.java))
            overridePendingTransition(0, 0)
        }

        val onSuccessHandler: (List<Map<String, Any>>) -> Unit = { list ->
            emptyStateView.visibility = View.GONE
            // TODO: Implement logic to render the 'list' items in historyContainer
            Toast.makeText(this, "Loaded ${list.size} history records.", Toast.LENGTH_SHORT).show()
        }

        val onEmptyHandler: () -> Unit = {
            historyContainer.visibility = View.GONE
            emptyStateView.visibility = View.VISIBLE
            Toast.makeText(this, "No history found.", Toast.LENGTH_SHORT).show()
        }

        presenter.loadHistory(
            onSuccess = onSuccessHandler,
            onEmpty = onEmptyHandler
        )

    }
}