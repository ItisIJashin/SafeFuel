package com.example.safefuel.ui.history

interface HistoryContract {
    interface View {
        fun showHistory(list: List<Map<String, Any>>)
        fun showEmptyState()
    }

    interface Presenter {
        fun loadHistory()
        fun addHistory(day: Int, duration: String, usage: Double)
    }
}
