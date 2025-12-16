package com.example.safefuel.ui.login

import com.example.safefuel.data.repository.AuthRepository
import java.lang.ref.WeakReference

class LoginPresenter(
    private val repository: AuthRepository
) : LoginContract.Presenter {

    private var viewRef: WeakReference<LoginContract.View>? = null

    override fun attach(view: LoginContract.View) {
        viewRef = WeakReference(view)
    }

    override fun detach() {
        viewRef?.clear()
        viewRef = null
    }

    private fun view(): LoginContract.View? = viewRef?.get()

    override fun login(email: String, password: String) {
        if (email.isEmpty() || password.isEmpty()) {
            view()?.showLoginError("Please fill in all fields")
            return
        }

        val success = repository.login(email, password)

        if (success) {
            view()?.showLoginSuccess()
            view()?.navigateToDashboard()
        } else {
            view()?.showLoginError("Invalid email or password")
        }
    }

    override fun onRegisterClicked() {
        view()?.navigateToRegister()
    }

    override fun onForgotPasswordClicked() {
        view()?.navigateToForgotPassword()
    }
}