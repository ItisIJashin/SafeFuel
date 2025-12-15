package com.example.safefuel.ui.login

import com.example.safefuel.data.repository.AuthRepository

class LoginPresenter(
    private val view: LoginContract.View,
    private val repository: AuthRepository
) : LoginContract.Presenter {

    override fun login(email: String, password: String) {
        if (email.isEmpty() || password.isEmpty()) {
            view.showLoginError("Please fill in all fields")
            return
        }

        val success = repository.login(email, password)

        if (success) {
            view.showLoginSuccess()
        } else {
            view.showLoginError("Invalid email or password")
        }
    }
}
