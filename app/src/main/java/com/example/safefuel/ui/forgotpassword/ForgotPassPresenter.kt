package com.example.safefuel.ui.forgotpassword

import com.example.safefuel.data.repository.AuthRepository

class ForgotPassPresenter(
    private val view: ForgotPassContract.View,
    private val repository: AuthRepository
) : ForgotPassContract.Presenter {

    override fun resetPassword(loginInput: String, newPassword: String, confirmPassword: String) {

        if (loginInput.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            view.showError("All fields are required.")
            return
        }

        if (!repository.userExists(loginInput)) {
            view.showError("User not found.")
            return
        }

        if (newPassword.length < 6) {
            view.showError("Password must be at least 6 characters.")
            return
        }

        if (newPassword != confirmPassword) {
            view.showError("Passwords do not match.")
            return
        }

        repository.updatePassword(loginInput, newPassword)

        view.showSuccess("Password reset successful!")
    }
}
