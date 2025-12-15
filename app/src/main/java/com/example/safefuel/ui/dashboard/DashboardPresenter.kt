package com.example.safefuel.ui.dashboard

import com.example.safefuel.data.repository.AuthRepository
import java.lang.ref.WeakReference

class DashboardPresenter(
    private val repository: AuthRepository
) : DashboardContract.Presenter {

    private var viewRef: WeakReference<DashboardContract.View>? = null

    override fun attach(view: DashboardContract.View) {
        viewRef = WeakReference(view)
    }

    override fun detach() {
        viewRef?.clear()
        viewRef = null
    }

    private fun view(): DashboardContract.View? = viewRef?.get()

    override fun loadUserInfo() {
        val username = repository.getSavedUsername()

        val displayUsername = username.takeIf { !it.isNullOrEmpty() } ?: "User"

        view()?.showUsername(displayUsername)
    }

    override fun onDevicesClicked() {

        view()?.navigateToDevices?.invoke()
    }

    override fun onUsageClicked() {
        view()?.navigateToUsage?.invoke()
    }

    override fun onHistoryClicked() {
        view()?.navigateToHistory?.invoke()
    }

    override fun onNotificationsClicked() {
        view()?.navigateToNotifications?.invoke()
    }
}