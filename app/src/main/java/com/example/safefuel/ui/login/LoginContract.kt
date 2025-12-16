package com.example.safefuel.ui.login

interface LoginContract {
    interface View {
        fun showLoginSuccess()
        fun showLoginError(message: String)
        fun navigateToDashboard()
        fun navigateToRegister()
        fun navigateToForgotPassword()
    }

    interface Presenter {
        fun attach(view: View)
        fun detach()

        fun login(email: String, password: String)
        fun onRegisterClicked()
        fun onForgotPasswordClicked()
    }
}