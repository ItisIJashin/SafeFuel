package com.example.safefuel.ui.dashboard

interface DashboardContract {

    interface View {
        fun showUsername(username: String)


        val navigateToDevices: () -> Unit
        val navigateToUsage: () -> Unit
        val navigateToHistory: () -> Unit
        val navigateToNotifications: () -> Unit
    }

    interface Presenter {
        fun attach(view: View)
        fun detach()
        fun loadUserInfo()
        fun onDevicesClicked()
        fun onUsageClicked()
        fun onHistoryClicked()
        fun onNotificationsClicked()
    }
}