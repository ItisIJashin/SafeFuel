package com.example.safefuel.ui.history

interface HistoryContract {

    interface View {
    }

    interface Presenter {
        fun loadHistory(
            onSuccess: (List<Map<String, Any>>) -> Unit,
            onEmpty: () -> Unit
        )

        fun addHistory(
            day: Int,
            duration: String,
            usage: Double,
            onSaved: () -> Unit,
            onSaveError: () -> Unit
        )
    }
}