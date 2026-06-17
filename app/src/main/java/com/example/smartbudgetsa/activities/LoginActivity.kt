package com.example.smartbudgetsa.activities

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.smartbudgetsa.R
import com.example.smartbudgetsa.data.AppDatabase
import com.google.android.material.button.MaterialButton
import com.google.android.material.checkbox.MaterialCheckBox
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textview.MaterialTextView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class LoginActivity : AppCompatActivity() {

    private lateinit var etUsername: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var cbRememberMe: MaterialCheckBox
    private lateinit var btnLogin: MaterialButton
    private lateinit var tvForgotPassword: MaterialTextView
    private lateinit var tvSignUpLink: MaterialTextView
    private lateinit var database: AppDatabase
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        database = AppDatabase.getInstance(this)
        sharedPreferences = getSharedPreferences("SmartBudgetPrefs", MODE_PRIVATE)

        initializeViews()
        loadSavedCredentials()
        setupClickListeners()
    }

    private fun initializeViews() {
        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        cbRememberMe = findViewById(R.id.cbRememberMe)
        btnLogin = findViewById(R.id.btnLogin)
        tvForgotPassword = findViewById(R.id.tvForgotPassword)
        tvSignUpLink = findViewById(R.id.tvSignUpLink)
    }

    private fun loadSavedCredentials() {
        val savedUsername = sharedPreferences.getString("username", "")
        val rememberMe = sharedPreferences.getBoolean("rememberMe", false)

        if (rememberMe && savedUsername != null && savedUsername.isNotEmpty()) {
            etUsername.setText(savedUsername)
            cbRememberMe.isChecked = true
        }
    }

    private fun setupClickListeners() {
        btnLogin.setOnClickListener {
            loginUser()
        }

        tvForgotPassword.setOnClickListener {
            Toast.makeText(this, "Password reset feature coming soon!", Toast.LENGTH_SHORT).show()
        }

        tvSignUpLink.setOnClickListener {
            val intent = Intent(this, SignUpActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun loginUser() {
        val username = etUsername.text.toString().trim()
        val password = etPassword.text.toString().trim()

        when {
            username.isEmpty() -> {
                etUsername.error = "Username is required"
                return
            }
            password.isEmpty() -> {
                etPassword.error = "Password is required"
                return
            }
        }

        btnLogin.isEnabled = false
        btnLogin.text = "Logging in..."

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val user = database.userDao().login(username, password)

                withContext(Dispatchers.Main) {
                    if (user != null) {
                        Toast.makeText(this@LoginActivity, "Welcome ${user.fullName}!", Toast.LENGTH_SHORT).show()

                        if (cbRememberMe.isChecked) {
                            val editor = sharedPreferences.edit()
                            editor.putString("username", username)
                            editor.putBoolean("rememberMe", true)
                            editor.apply()
                        } else {
                            val editor = sharedPreferences.edit()
                            editor.remove("username")
                            editor.remove("rememberMe")
                            editor.apply()
                        }

                        val intent = Intent(this@LoginActivity, DashboardActivity::class.java)
                        intent.putExtra("username", username)
                        intent.putExtra("fullName", user.fullName)
                        startActivity(intent)
                        finish()
                    } else {
                        Toast.makeText(this@LoginActivity, "Invalid username or password. Please try again.", Toast.LENGTH_LONG).show()
                        btnLogin.isEnabled = true
                        btnLogin.text = "LOGIN"
                        etPassword.text?.clear()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@LoginActivity, "Login error: ${e.message}", Toast.LENGTH_SHORT).show()
                    btnLogin.isEnabled = true
                    btnLogin.text = "LOGIN"
                }
            }
        }
    }
}