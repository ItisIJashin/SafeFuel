package com.example.safefuel.ui.devices

import com.example.safefuel.data.repository.AuthRepository
import java.lang.ref.WeakReference

class DevicesPresenter(

    private val repository: AuthRepository
) : DevicesContract.Presenter {

    private var viewRef: WeakReference<DevicesContract.View>? = null

    override fun attach(view: DevicesContract.View) {
        viewRef = WeakReference(view)
    }

    override fun detach() {
        viewRef?.clear()
        viewRef = null
    }

    private fun view(): DevicesContract.View? = viewRef?.get()

    override fun loadDevices() {

        val devices = listOf("Sensor 1")

        if (devices.isNotEmpty()) {
            view()?.showDevices(devices)
        } else {
            view()?.showEmptyState()
        }
    }

    override fun onDashboardClicked() {
        view()?.navigateToDashboard()
    }

    override fun onUsageClicked() {
        view()?.navigateToUsage()
    }

    override fun onHistoryClicked() {
        view()?.navigateToHistory()
    }

    override fun onNotificationsClicked() {
        view()?.navigateToNotifications()
    }

    override fun onDeviceClicked(deviceName: String) {
        view()?.navigateToSensorDevice()
    }
}