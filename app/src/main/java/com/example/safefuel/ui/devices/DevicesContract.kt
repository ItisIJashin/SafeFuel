package com.example.safefuel.ui.devices

interface DevicesContract {

    interface View {
        fun showDevices(devices: List<String>)
        fun showEmptyState()

        fun navigateToDashboard()
        fun navigateToUsage()
        fun navigateToHistory()
        fun navigateToNotifications()
        fun navigateToSensorDevice()
    }

    interface Presenter {
        fun attach(view: View)
        fun detach()

        fun loadDevices()

        fun onDashboardClicked()
        fun onUsageClicked()
        fun onHistoryClicked()
        fun onNotificationsClicked()
        fun onDeviceClicked(deviceName: String)
    }
}