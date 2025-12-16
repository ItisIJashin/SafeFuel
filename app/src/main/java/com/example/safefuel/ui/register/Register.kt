package com.example.safefuel.ui.register

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.safefuel.R
import com.example.safefuel.data.repository.AuthRepository

class RegisterActivity : AppCompatActivity(), RegisterContract.View {

    private val presenter: RegisterContract.Presenter by lazy {
        RegisterPresenter(AuthRepository(this))
    }

    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etUsername = findViewById<EditText>(R.id.Username)
        val etEmail = findViewById<EditText>(R.id.Email)
        etPassword = findViewById(R.id.Password)
        etConfirmPassword = findViewById(R.id.ConfirmPassword)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        presenter.attach(this)

        btnRegister.setOnClickListener {
            presenter.register(
                username = etUsername.text.toString().trim(),
                email = etEmail.text.toString().trim(),
                password = etPassword.text.toString().trim(),
                confirmPassword = etConfirmPassword.text.toString().trim()
            )
        }
    }

    override fun showRegistrationSuccess() {
        Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show()
    }

    override fun showRegistrationError(message: String, clearPasswords: Boolean) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()

        if (clearPasswords) {
            etPassword.text.clear()
            etConfirmPassword.text.clear()
            etPassword.requestFocus()
        }
    }

    override fun closeScreen() {
        finish()
    }

    override fun onDestroy() {
        presenter.detach()
        super.onDestroy()
    }
}