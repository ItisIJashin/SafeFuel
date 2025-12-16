package com.example.safefuel.ui.history

import com.example.safefuel.data.repository.AuthRepository

class HistoryPresenter(
    private val repository: AuthRepository
) : HistoryContract.Presenter {

    override fun loadHistory(onSuccess: (List<Map<String, Any>>) -> Unit, onEmpty: () -> Unit) {
        val list = repository.getHistory()

        if (list.isEmpty()) {
            onEmpty.invoke()
        } else {
            onSuccess.invoke(list)
        }
    }


    override fun addHistory(
        day: Int,
        duration: String,
        usage: Double,
        onSaved: () -> Unit,
        onSaveError: () -> Unit
    ) {
        try {

            repository.saveHistory(day, duration, usage)


            onSaved.invoke()

        } catch (e: Exception) {

            onSaveError.invoke()
        }
    }
}