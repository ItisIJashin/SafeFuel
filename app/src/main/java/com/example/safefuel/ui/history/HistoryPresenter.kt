package com.example.safefuel.ui.history

import com.example.safefuel.data.repository.AuthRepository

class HistoryPresenter(
    private val view: HistoryContract.View,
    private val repository: AuthRepository
) : HistoryContract.Presenter {

    override fun loadHistory() {
        val list = repository.getHistory()
        if (list.isEmpty()) {
            view.showEmptyState()
        } else {
            view.showHistory(list)
        }
    }

    override fun addHistory(day: Int, duration: String, usage: Double) {
        repository.saveHistory(day, duration, usage)
        loadHistory()
    }
}
