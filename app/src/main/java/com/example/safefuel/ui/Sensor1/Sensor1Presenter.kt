package com.example.safefuel.ui.sensor1

import android.content.Context

class Sensor1Presenter(
    private val context: Context,
    private val view: Sensor1Contract.View
) : Sensor1Contract.Presenter {

    private val sharedPref = context.getSharedPreferences("SensorPrefs", Context.MODE_PRIVATE)

    override fun loadSavedData() {
        val medium = sharedPref.getString("fuelType", "")
        val tankType = sharedPref.getString("location", "")
        val volume = sharedPref.getString("volume", "")
        view.showSavedData(medium, tankType, volume)
    }

    override fun saveSensorData(medium: String, tankType: String, volume: String) {
        val editor = sharedPref.edit()
        editor.putString("fuelType", medium)
        editor.putString("location", tankType)
        editor.putString("volume", volume)
        editor.apply()
        view.showMessage("Sensor updated successfully!")
        view.close()
    }
}
