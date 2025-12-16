package com.example.safefuel.ui.usage

import com.example.safefuel.data.repository.AuthRepository

class UsagePresenter(
    private val repository: AuthRepository
) : UsageContract.Presenter {

    override fun loadUsage(onSuccess: (List<Map<String, Any>>) -> Unit, onEmpty: () -> Unit) {
        val data = repository.getUsage()

        if (data.isNotEmpty()) {
            onSuccess.invoke(data)
        } else {
            onEmpty.invoke()
        }
    }
}