package com.example.safefuel.ui.sensordevice

interface SensordeviceContract {
    interface View {
        fun showSensorInfo(fuelType: String, modifyText: String)
        fun showMessage(message: String)
        fun navigateToDevices()
    }

    interface Presenter {
        fun loadSensorInfo()
        fun disconnectDevice()
    }
}
