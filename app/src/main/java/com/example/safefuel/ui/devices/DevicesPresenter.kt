package com.example.safefuel.ui.devices

import com.example.safefuel.data.repository.AuthRepository

class DevicesPresenter(

    private val repository: AuthRepository
) : DevicesContract.Presenter {

    override fun loadDevices(onSuccess: (List<String>) -> Unit, onEmpty: () -> Unit) {

        val devices = listOf("Sensor 1")

        if (devices.isNotEmpty()) {
            onSuccess.invoke(devices)
        } else {
            onEmpty.invoke()
        }
    }
}