package com.example.safefuel.ui.usage

interface UsageContract {
    interface View {
        fun showUsageData(list: List<Map<String, Any>>)
        fun showEmptyState()
    }

    interface Presenter {
        fun loadUsage()
    }
}
