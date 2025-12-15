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

class ForgotPasswordActivity : AppCompatActivity() {

    private lateinit var repository: AuthRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_pass)

        repository = AuthRepository(this)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etNewPassword = findViewById<EditText>(R.id.etNewPassword)
        val etConPassword = findViewById<EditText>(R.id.etConPassword)
        val btnSave = findViewById<Button>(R.id.btnLogin)

        btnSave.setOnClickListener {
            val emailOrUsername = etEmail.text.toString().trim()
            val newPass = etNewPassword.text.toString().trim()
            val conPass = etConPassword.text.toString().trim()

            if (emailOrUsername.isEmpty() || newPass.isEmpty() || conPass.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (newPass != conPass) {
                Toast.makeText(this, "Passwords do not match!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!repository.userExists(emailOrUsername)) {
                Toast.makeText(this, "User not found!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Update password using repository
            repository.updatePassword(emailOrUsername, newPass)
            Toast.makeText(this, "Password Updated Successfully!", Toast.LENGTH_SHORT).show()

            if (repository.login(emailOrUsername, newPass)) {
                Toast.makeText(this, "You can now login!", Toast.LENGTH_SHORT).show()
            }

            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
