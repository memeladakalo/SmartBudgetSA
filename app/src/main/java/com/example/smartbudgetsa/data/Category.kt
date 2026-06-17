package com.example.smartbudgetsa.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Category Entity - Represents an expense category
 * Examples: Food, Transport, Entertainment, Bills, Shopping, etc.
 */
@Entity(tableName = "categories")
data class Category(
    @PrimaryKey(autoGenerate = true)
    val categoryId: Long = 0,  // Auto-generated unique ID

    val categoryName: String,   // Name of the category (e.g., "Food")
    val categoryIcon: String? = null,  // Optional: store icon name or emoji
    val categoryColor: String? = null, // Optional: store color code

    // Timestamp when category was created (useful for sorting)
    val createdAt: Long = System.currentTimeMillis()
)