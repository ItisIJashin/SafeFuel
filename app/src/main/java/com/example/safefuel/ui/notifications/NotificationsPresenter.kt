package com.example.safefuel.ui.notifications

import com.example.safefuel.data.repository.AuthRepository

class NotificationsPresenter(
    private val view: NotificationsContract.View,
    private val repository: AuthRepository
) : NotificationsContract.Presenter {

    override fun loadNotifications() {
        val list = repository.getNotifications()
        if (list.isEmpty()) {
            view.showEmptyState()
        } else {
            view.showNotifications(list.reversed()) // newest first
        }
    }

    override fun addNotification(title: String, message: String) {
        repository.saveNotification(title, message)
        loadNotifications()
    }
}
