package com.example.safefuel.ui.sensordevice

import android.content.Context
import com.example.safefuel.data.repository.AuthRepository

class SensordevicePresenter(
    private val context: Context,
) : SensordeviceContract.Presenter {

    private val authRepository = AuthRepository(context)

    override fun loadSensorInfo(
        onInfoLoaded: (fuelType: String, modifyText: String) -> Unit
    ) {
        val sharedPref = context.getSharedPreferences("SensorPrefs", Context.MODE_PRIVATE)
        val fuelType = sharedPref.getString("fuelType", "LPG") ?: "LPG"
        val location = sharedPref.getString("location", "")
        val volume = sharedPref.getString("volume", "")

        val modifyText = if (!location.isNullOrEmpty() || !volume.isNullOrEmpty()) {
            "Updated: $location | Volume: $volume"
        } else {
            "(Please modify)"
        }

        onInfoLoaded.invoke(fuelType, modifyText)
    }

    override fun disconnectDevice(
        onSuccess: (message: String) -> Unit,
        onNavigate: () -> Unit
    ) {
        authRepository.saveHistory(day = 25, duration = "2 hrs", usage = 2.3)

        onSuccess.invoke("Device disconnected and saved to history")
        onNavigate.invoke()
    }
}