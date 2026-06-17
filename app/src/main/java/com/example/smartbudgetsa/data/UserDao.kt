package com.example.smartbudgetsa.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object (DAO) for User operations
 * Contains all database queries for the users table
 */
@Dao
interface UserDao {

    // Insert a new user (sign up)
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertUser(user: User): Long

    // Login check - returns user if username and password match
    @Query("SELECT * FROM users WHERE username = :username AND password = :password")
    suspend fun login(username: String, password: String): User?

    // Check if username already exists
    @Query("SELECT COUNT(*) FROM users WHERE username = :username")
    suspend fun isUsernameTaken(username: String): Int

    // Get user by username
    @Query("SELECT * FROM users WHERE username = :username")
    suspend fun getUserByUsername(username: String): User?

    // Update user profile
    @Update
    suspend fun updateUser(user: User)

    // Delete user account
    @Delete
    suspend fun deleteUser(user: User)
}