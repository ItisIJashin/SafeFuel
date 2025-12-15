package com.example.safefuel.ui.notifications

interface NotificationsContract {
    interface View {
        fun showNotifications(list: List<Map<String, Any>>)
        fun showEmptyState()
    }

    interface Presenter {
        fun loadNotifications()
        fun addNotification(title: String, message: String)
    }
}
