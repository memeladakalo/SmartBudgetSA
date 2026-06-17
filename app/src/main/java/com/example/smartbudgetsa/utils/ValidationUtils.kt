package com.example.smartbudgetsa.utils

import android.widget.EditText
import com.google.android.material.textfield.TextInputEditText

/**
 * ValidationUtils - Helper functions for input validation
 * Using Object = singleton pattern - one instance shared globally
 */
object ValidationUtils {

    /**
     * Check if a string is empty or null
     */
    fun isEmpty(text: String?): Boolean {
        return text.isNullOrBlank()
    }

    /**
     * Check if EditText is empty and show error if needed
     * @return true if empty, false if not empty
     */
    fun isEditTextEmpty(editText: TextInputEditText, errorMessage: String): Boolean {
        val text = editText.text.toString().trim()
        if (isEmpty(text)) {
            editText.error = errorMessage
            return true
        }
        return false
    }

    /**
     * Validate email format
     */
    fun isValidEmail(email: String): Boolean {
        val emailPattern = android.util.Patterns.EMAIL_ADDRESS
        return !isEmpty(email) && emailPattern.matcher(email).matches()
    }

    /**
     * Validate password strength
     * Requirements: at least 8 characters, one uppercase, one lowercase
     */
    fun isValidPassword(password: String): Boolean {
        if (password.length < 8) return false
        if (!password.any { it.isUpperCase() }) return false
        if (!password.any { it.isLowerCase() }) return false
        return true
    }

    /**
     * Validate numeric value (for amounts)
     */
    fun isValidNumber(numberText: String): Boolean {
        if (isEmpty(numberText)) return false
        return try {
            val number = numberText.toDouble()
            number > 0
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Validate that minimum is less than maximum
     */
    fun isValidRange(minimum: Double, maximum: Double): Boolean {
        return minimum < maximum
    }

    /**
     * Validate date format (yyyy-MM-dd)
     */
    fun isValidDate(dateString: String): Boolean {
        if (isEmpty(dateString)) return false
        return try {
            val parts = dateString.split("-")
            if (parts.size != 3) return false
            val year = parts[0].toInt()
            val month = parts[1].toInt()
            val day = parts[2].toInt()
            year in 1900..2100 && month in 1..12 && day in 1..31
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Validate time format (HH:mm)
     */
    fun isValidTime(timeString: String): Boolean {
        if (isEmpty(timeString)) return false
        return try {
            val parts = timeString.split(":")
            if (parts.size != 2) return false
            val hour = parts[0].toInt()
            val minute = parts[1].toInt()
            hour in 0..23 && minute in 0..59
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Get validation error message for password
     */
    fun getPasswordErrorMessage(): String {
        return "Password must contain at least 8 characters, one uppercase and one lowercase letter"
    }

    /**
     * Check if two passwords match
     */
    fun doPasswordsMatch(password: String, confirmPassword: String): Boolean {
        return password == confirmPassword
    }

    /**
     * Validate username (no spaces, at least 3 characters)
     */
    fun isValidUsername(username: String): Boolean {
        if (isEmpty(username)) return false
        if (username.length < 3) return false
        if (username.contains(" ")) return false
        return true
    }

    /**
     * Get username validation message
     */
    fun getUsernameErrorMessage(): String {
        return "Username must be at least 3 characters and contain no spaces"
    }
}