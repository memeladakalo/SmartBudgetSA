package com.example.smartbudgetsa.data

import androidx.room.Entity
import androidx.room.PrimaryKey


/**
 * BudgetGoal Entity - Stores monthly budget goals
 * Only one record exists (id = 1) for simplicity
 */
@Entity(tableName = "budget_goals")
data class BudgetGoal(
    @PrimaryKey(autoGenerate = false)  // Fixed ID (always 1)
    val id: Int = 1,  // Only one record, always ID = 1

    val minimumAmount: Double,  // Minimum monthly spending goal
    val maximumAmount: Double,  // Maximum monthly spending goal

    // Optional: Track which month/year this applies to
    val month: Int = System.currentTimeMillis().let {
        java.util.Calendar.getInstance().get(java.util.Calendar.MONTH) + 1
    },
    val year: Int = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR),

    val updatedAt: Long = System.currentTimeMillis()
)