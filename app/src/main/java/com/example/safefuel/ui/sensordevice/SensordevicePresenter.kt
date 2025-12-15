package com.example.safefuel.ui.sensordevice

import android.content.Context
import com.example.safefuel.data.repository.AuthRepository

class SensordevicePresenter(
    private val context: Context,
    private val view: SensordeviceContract.View
) : SensordeviceContract.Presenter {

    private val authRepository = AuthRepository(context)

    override fun loadSensorInfo() {
        val sharedPref = context.getSharedPreferences("SensorPrefs", Context.MODE_PRIVATE)
        val fuelType = sharedPref.getString("fuelType", "LPG") ?: "LPG"
        val location = sharedPref.getString("location", "")
        val volume = sharedPref.getString("volume", "")

        val modifyText = if (!location.isNullOrEmpty() || !volume.isNullOrEmpty()) {
            "Updated: $location | Volume: $volume"
        } else {
            "(Please modify)"
        }

        view.showSensorInfo(fuelType, modifyText)
    }

    override fun disconnectDevice() {
        authRepository.saveHistory(day = 25, duration = "2 hrs", usage = 2.3)
        view.showMessage("Device disconnected and saved to history")
        view.navigateToDevices()
    }
}
