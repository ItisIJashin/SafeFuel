package com.example.safefuel.ui.register

interface RegisterContract {

    interface View {
        fun showRegistrationSuccess()
        fun showRegistrationError(message: String)
    }

    interface Presenter {
        fun register(username: String, email: String, password: String, confirmPassword: String)
    }
}
