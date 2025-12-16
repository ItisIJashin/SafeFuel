package com.example.safefuel.ui.notifications

interface NotificationsContract {

    interface View {
    }

    interface Presenter {
        fun loadNotifications(
            onSuccess: (List<Map<String, Any>>) -> Unit,
            onEmpty: () -> Unit
        )

        fun addNotification(
            title: String,
            message: String,
            onSaved: () -> Unit,
            onSaveError: () -> Unit
        )
    }
}