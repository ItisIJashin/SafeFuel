package com.example.safefuel.ui.sensor1

interface Sensor1Contract {
    interface View {
        fun showSavedData(medium: String?, tankType: String?, volume: String?)
        fun showMessage(message: String)
        fun close()
    }

    interface Presenter {
        fun loadSavedData()
        fun saveSensorData(medium: String, tankType: String, volume: String)
    }
}
