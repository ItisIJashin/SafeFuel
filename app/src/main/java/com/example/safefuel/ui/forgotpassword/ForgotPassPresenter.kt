package com.example.safefuel.ui.forgotpassword

import com.example.safefuel.data.repository.AuthRepository
import java.lang.ref.WeakReference

class ForgotPassPresenter(
    private val repository: AuthRepository
) : ForgotPassContract.Presenter {

    private var viewRef: WeakReference<ForgotPassContract.View>? = null

    override fun attach(view: ForgotPassContract.View) {
        viewRef = WeakReference(view)
    }

    override fun detach() {
        viewRef?.clear()
        viewRef = null
    }

    private fun view(): ForgotPassContract.View? = viewRef?.get()

    override fun resetPassword(
        loginInput: String,
        newPassword: String,
        confirmPassword: String
    ) {

        if (loginInput.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            view()?.showResetError("All fields are required.")
            return
        }

        if (!repository.userExists(loginInput)) {
            view()?.showResetError("User not found.")
            return
        }

        if (newPassword.length < 6) {
            view()?.showResetError("Password must be at least 6 characters.")
            return
        }

        if (newPassword != confirmPassword) {
            view()?.showResetError("Passwords do not match.")
            return
        }

        repository.updatePassword(loginInput, newPassword)

        view()?.showResetSuccess("Password reset successful!")
        view()?.navigateToLogin()
    }
}