package com.example.safefuel.ui.forgotpassword

interface ForgotPassContract {

    interface View {
        fun showResetSuccess(message: String)
        fun showResetError(message: String)
        fun navigateToLogin()
    }

    interface Presenter {
        fun attach(view: View)
        fun detach()

        fun resetPassword(
            loginInput: String,
            newPassword: String,
            confirmPassword: String
        )
    }
}