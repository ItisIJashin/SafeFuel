package com.example.safefuel.ui.register

import android.util.Patterns
import com.example.safefuel.data.repository.AuthRepository

class RegisterPresenter(
    private val view: RegisterContract.View,
    private val repository: AuthRepository
) : RegisterContract.Presenter {

    override fun register(username: String, email: String, password: String, confirmPassword: String) {

        if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            view.showRegistrationError("All fields are required.")
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            view.showRegistrationError("Please enter a valid email.")
            return
        }

        if (password.length < 6) {
            view.showRegistrationError("Password must be at least 6 characters.")
            return
        }

        if (password != confirmPassword) {
            view.showRegistrationError("Passwords do not match.")
            return
        }

        if (repository.userExists(username) || repository.userExists(email)) {
            view.showRegistrationError("Username or email already exists.")
            return
        }

        repository.saveUser(username, email, password)

        view.showRegistrationSuccess()
    }
}
