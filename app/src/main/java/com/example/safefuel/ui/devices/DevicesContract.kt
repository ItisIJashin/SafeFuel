package com.example.safefuel.ui.devices

interface DevicesContract {

    interface View {
    }

    interface Presenter {
        fun loadDevices(
            onSuccess: (List<String>) -> Unit,
            onEmpty: () -> Unit
        )
    }
}