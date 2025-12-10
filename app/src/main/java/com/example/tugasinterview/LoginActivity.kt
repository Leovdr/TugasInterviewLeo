package com.example.tugasinterview

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.textfield.TextInputEditText

class LoginActivity : AppCompatActivity() {

    private val hardcodedEmail = "test@example.com"
    private val hardcodedPassword = "12345678"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etEmail = findViewById<TextInputEditText>(R.id.emailEditText)
        val etPassword = findViewById<TextInputEditText>(R.id.passwordEditText)
        val btnLogin = findViewById<Button>(R.id.loginButton)

        btnLogin.setOnClickListener { view ->
            val email = etEmail.text?.toString()?.trim() ?: ""
            val password = etPassword.text?.toString()?.trim() ?: ""
            doLogin(email, password, view)
        }
    }

    private fun doLogin(email: String, password: String, view: View) {
        val isValid = email == hardcodedEmail && password == hardcodedPassword

        if (isValid) {
            Snackbar.make(view, "Login sukses", Snackbar.LENGTH_SHORT).show()
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()
        } else {
            Snackbar.make(view, "Email atau password salah", Snackbar.LENGTH_SHORT).show()
        }
    }
}
