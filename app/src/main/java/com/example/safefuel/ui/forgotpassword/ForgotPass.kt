package com.example.safefuel.ui.forgotpassword

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.safefuel.R
import com.example.safefuel.data.repository.AuthRepository
import com.example.safefuel.ui.login.LoginActivity

class ForgotPasswordActivity : AppCompatActivity(), ForgotPassContract.View {

    private val presenter: ForgotPassContract.Presenter by lazy {
        ForgotPassPresenter(AuthRepository(this))
    }

    private lateinit var etEmail: EditText
    private lateinit var etNewPassword: EditText
    private lateinit var etConPassword: EditText
    private lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_pass)

        etEmail = findViewById(R.id.etEmail)
        etNewPassword = findViewById(R.id.etNewPassword)
        etConPassword = findViewById<EditText>(R.id.etConPassword)
        btnSave = findViewById(R.id.btnLogin)

        presenter.attach(this)

        btnSave.setOnClickListener {
            val emailOrUsername = etEmail.text.toString().trim()
            val newPass = etNewPassword.text.toString().trim()
            val conPass = etConPassword.text.toString().trim()

            presenter.resetPassword(
                loginInput = emailOrUsername,
                newPassword = newPass,
                confirmPassword = conPass
            )
        }
    }

    override fun showResetSuccess(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        Toast.makeText(this, "You can now login!", Toast.LENGTH_SHORT).show()
    }

    override fun showResetError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()

        etEmail.error = null
        etNewPassword.error = null
        etConPassword.error = null

        when {
            message.contains("All fields") -> {
            }

            message.contains("Passwords do not match") -> etConPassword.error = message

            else -> etEmail.error = message
        }
    }

    override fun navigateToLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }

    override fun onDestroy() {
        presenter.detach()
        super.onDestroy()
    }
}