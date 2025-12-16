package com.example.safefuel.ui.sensordevice

interface SensordeviceContract {
    interface View {
    }

    interface Presenter {

        fun loadSensorInfo(
            onInfoLoaded: (fuelType: String, modifyText: String) -> Unit
        )

        fun disconnectDevice(
            onSuccess: (message: String) -> Unit,
            onNavigate: () -> Unit
        )
    }
}