package com.example.safefuel.ui.usage

import com.example.safefuel.data.repository.AuthRepository

class UsagePresenter(
    private val view: UsageContract.View,
    private val repository: AuthRepository
) : UsageContract.Presenter {

    override fun loadUsage() {
        val data = repository.getUsage()
        if (data.isNotEmpty()) {
            view.showUsageData(data)
        } else {
            view.showEmptyState()
        }
    }
}
