package com.example.safefuel.ui.notifications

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

class Notifications : AppCompatActivity() {

    private val presenter: NotificationsContract.Presenter by lazy {
        NotificationsPresenter(AuthRepository(this))
    }

    private lateinit var notificationContainer: LinearLayout
    private lateinit var emptyStateView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notifications)

        val backButton: ImageButton = findViewById(R.id.btn_back)

        notificationContainer = findViewById(R.id.notifications_list_container)
        emptyStateView = findViewById(R.id.tvEmptyState)

        backButton.setOnClickListener {
            val intent = Intent(this, DashboardActivity::class.java)
            startActivity(intent)
            finish()
        }

        val onSuccessHandler: (List<Map<String, Any>>) -> Unit = { list ->
            emptyStateView.visibility = View.GONE
            notificationContainer.visibility = View.VISIBLE

            Toast.makeText(this, "Loaded ${list.size} notifications.", Toast.LENGTH_SHORT).show()
        }

        val onEmptyHandler: () -> Unit = {
            notificationContainer.visibility = View.GONE
            emptyStateView.visibility = View.VISIBLE
            Toast.makeText(this, "No new notifications.", Toast.LENGTH_SHORT).show()
        }

        presenter.loadNotifications(
            onSuccess = onSuccessHandler,
            onEmpty = onEmptyHandler
        )
    }
}