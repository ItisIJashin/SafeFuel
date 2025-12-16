package com.example.safefuel.ui.notifications

import com.example.safefuel.data.repository.AuthRepository

class NotificationsPresenter(
    private val repository: AuthRepository
) : NotificationsContract.Presenter {

    override fun loadNotifications(onSuccess: (List<Map<String, Any>>) -> Unit, onEmpty: () -> Unit) {
        val list = repository.getNotifications()

        if (list.isEmpty()) {
            onEmpty.invoke()
        } else {
            onSuccess.invoke(list.reversed())
        }
    }

    override fun addNotification(
        title: String,
        message: String,
        onSaved: () -> Unit,
        onSaveError: () -> Unit
    ) {
        try {
            repository.saveNotification(title, message)

            onSaved.invoke()


        } catch (e: Exception) {
            onSaveError.invoke()
        }
    }
}