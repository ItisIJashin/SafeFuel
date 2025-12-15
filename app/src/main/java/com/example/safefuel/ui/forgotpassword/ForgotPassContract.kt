package com.example.safefuel.ui.forgotpassword

interface ForgotPassContract {

    interface View {
        fun showSuccess(message: String)
        fun showError(message: String)
    }

    interface Presenter {
        fun resetPassword(loginInput: String, newPassword: String, confirmPassword: String)
    }
}
