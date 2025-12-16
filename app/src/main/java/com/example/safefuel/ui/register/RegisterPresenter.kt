package com.example.safefuel.ui.register

import android.util.Patterns
import com.example.safefuel.data.repository.AuthRepository
import java.lang.ref.WeakReference

class RegisterPresenter(
    private val repository: AuthRepository
) : RegisterContract.Presenter {

    private var viewRef: WeakReference<RegisterContract.View>? = null

    override fun attach(view: RegisterContract.View) {
        viewRef = WeakReference(view)
    }

    override fun detach() {
        viewRef?.clear()
        viewRef = null
    }

    private fun view(): RegisterContract.View? = viewRef?.get()

    override fun register(
        username: String,
        email: String,
        password: String,
        confirmPassword: String
    ) {

        if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            view()?.showRegistrationError("All fields are required.", clearPasswords = false)
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            view()?.showRegistrationError("Please enter a valid email.", clearPasswords = false)
            return
        }

        if (password.length < 6) {
            view()?.showRegistrationError("Password must be at least 6 characters.", clearPasswords = true)
            return
        }

        if (password != confirmPassword) {
            view()?.showRegistrationError("Passwords do not match.", clearPasswords = true)
            return
        }

        if (repository.userExists(username) || repository.userExists(email)) {
            view()?.showRegistrationError("Username or email already exists.", clearPasswords = false)
            return
        }

        repository.saveUser(username, email, password)

        view()?.showRegistrationSuccess()
        view()?.closeScreen()
    }
}