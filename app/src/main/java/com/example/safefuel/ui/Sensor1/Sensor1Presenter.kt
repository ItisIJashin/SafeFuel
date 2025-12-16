package com.example.safefuel.ui.sensor1

import android.content.Context

class Sensor1Presenter(
    private val context: Context
) : Sensor1Contract.Presenter {

    private val sharedPref = context.getSharedPreferences("SensorPrefs", Context.MODE_PRIVATE)

    override fun loadSavedData(
        onDataLoaded: (medium: String?, tankType: String?, volume: String?) -> Unit
    ) {
        val medium = sharedPref.getString("fuelType", null)
        val tankType = sharedPref.getString("location", null)
        val volume = sharedPref.getString("volume", null)

        onDataLoaded.invoke(medium, tankType, volume)
    }

    override fun saveSensorData(
        medium: String,
        tankType: String,
        volume: String,
        onSuccess: (message: String) -> Unit,
        onClose: () -> Unit
    ) {
        val editor = sharedPref.edit()
        editor.putString("fuelType", medium)
        editor.putString("location", tankType)
        editor.putString("volume", volume)
        editor.apply()

        onSuccess.invoke("Sensor updated successfully!")
        onClose.invoke()
    }
}