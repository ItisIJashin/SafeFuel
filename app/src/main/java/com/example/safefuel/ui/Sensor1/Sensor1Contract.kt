package com.example.safefuel.ui.sensor1

interface Sensor1Contract {
    interface View {
    }

    interface Presenter {

        fun loadSavedData(
            onDataLoaded: (medium: String?, tankType: String?, volume: String?) -> Unit
        )

        fun saveSensorData(
            medium: String,
            tankType: String,
            volume: String,
            onSuccess: (message: String) -> Unit,
            onClose: () -> Unit
        )
    }
}