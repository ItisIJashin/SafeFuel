package com.example.safefuel.ui.usage

interface UsageContract {
    interface View {
    }

    interface Presenter {

        fun loadUsage(
            onSuccess: (List<Map<String, Any>>) -> Unit,
            onEmpty: () -> Unit
        )
    }
}