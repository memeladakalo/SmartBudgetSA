package com.example.smartbudgetsa.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * User Entity - Represents a user account in the database
 * This table stores all registered user information
 */
@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val userId: Long = 0,  // Auto-generated unique ID

    val fullName: String,
    val email: String,
    val phoneNumber: String,
    val username: String,   // Used for login
    val password: String,   // In real app, hash this!
    val isBiometricsEnabled: Boolean = false,
    val is2FAEnabled: Boolean = false
)