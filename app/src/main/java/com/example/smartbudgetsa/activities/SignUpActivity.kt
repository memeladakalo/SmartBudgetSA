package com.example.smartbudgetsa.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.smartbudgetsa.R
import com.example.smartbudgetsa.data.AppDatabase
import com.example.smartbudgetsa.data.User
import com.google.android.material.button.MaterialButton
import com.google.android.material.checkbox.MaterialCheckBox
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textview.MaterialTextView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SignUpActivity : AppCompatActivity() {

    private lateinit var etFullName: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPhoneNumber: TextInputEditText
    private lateinit var etUsername: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var cbTerms: MaterialCheckBox
    private lateinit var btnRegister: MaterialButton
    private lateinit var tvLoginLink: MaterialTextView
    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)

        database = AppDatabase.getInstance(this)
        initializeViews()
        setupClickListeners()
    }

    private fun initializeViews() {
        etFullName = findViewById(R.id.etFullName)
        etEmail = findViewById(R.id.etEmail)
        etPhoneNumber = findViewById(R.id.etPhoneNumber)
        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        cbTerms = findViewById(R.id.cbTerms)
        btnRegister = findViewById(R.id.btnRegister)
        tvLoginLink = findViewById(R.id.tvLoginLink)
    }

    private fun setupClickListeners() {
        btnRegister.setOnClickListener {
            registerUser()
        }

        tvLoginLink.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun registerUser() {
        val fullName = etFullName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val phoneNumber = etPhoneNumber.text.toString().trim()
        val username = etUsername.text.toString().trim()
        val password = etPassword.text.toString().trim()

        when {
            fullName.isEmpty() -> {
                etFullName.error = "Full name is required"
                return
            }
            email.isEmpty() -> {
                etEmail.error = "Email is required"
                return
            }
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                etEmail.error = "Enter a valid email address"
                return
            }
            phoneNumber.isEmpty() -> {
                etPhoneNumber.error = "Phone number is required"
                return
            }
            username.isEmpty() -> {
                etUsername.error = "Username is required"
                return
            }
            password.isEmpty() -> {
                etPassword.error = "Password is required"
                return
            }
            !isPasswordValid(password) -> {
                etPassword.error = "Password must be at least 8 characters with 1 uppercase and 1 lowercase letter"
                return
            }
            !cbTerms.isChecked -> {
                Toast.makeText(this, "Please agree to the Terms & Privacy Policy", Toast.LENGTH_SHORT).show()
                return
            }
        }

        btnRegister.isEnabled = false

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val usernameExists = database.userDao().isUsernameTaken(username) > 0

                if (usernameExists) {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(this@SignUpActivity, "Username already taken. Please choose another.", Toast.LENGTH_SHORT).show()
                        btnRegister.isEnabled = true
                    }
                    return@launch
                }

                val user = User(
                    fullName = fullName,
                    email = email,
                    phoneNumber = phoneNumber,
                    username = username,
                    password = password,
                    isBiometricsEnabled = false,
                    is2FAEnabled = false
                )

                val userId = database.userDao().insertUser(user)

                withContext(Dispatchers.Main) {
                    if (userId > 0) {
                        Toast.makeText(this@SignUpActivity, "Registration Successful!", Toast.LENGTH_LONG).show()
                        val intent = Intent(this@SignUpActivity, LoginActivity::class.java)
                        intent.putExtra("username", username)
                        startActivity(intent)
                        finish()
                    } else {
                        Toast.makeText(this@SignUpActivity, "Registration failed. Please try again.", Toast.LENGTH_SHORT).show()
                        btnRegister.isEnabled = true
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@SignUpActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                    btnRegister.isEnabled = true
                }
            }
        }
    }

    private fun isPasswordValid(password: String): Boolean {
        if (password.length < 8) return false
        if (!password.any { it.isUpperCase() }) return false
        if (!password.any { it.isLowerCase() }) return false
        return true
    }
}