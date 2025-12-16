package com.example.safefuel.ui.register

interface RegisterContract {

    interface View {
        fun showRegistrationSuccess()
        fun showRegistrationError(message: String, clearPasswords: Boolean)
        fun closeScreen()
    }

    interface Presenter {
        fun attach(view: View)
        fun detach()

        fun register(
            username: String,
            email: String,
            password: String,
            confirmPassword: String
        )
    }
}