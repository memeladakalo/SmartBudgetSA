package com.example.smartbudgetsa.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import java.util.Date

/**
 * Expense Entity - Represents a single expense transaction
 *
 * Foreign key links each expense to a category
 * OnDelete.CASCADE means: if a category is deleted, all its expenses are also deleted
 */
@Entity(
    tableName = "expenses",
    foreignKeys = [
        ForeignKey(
            entity = Category::class,
            parentColumns = ["categoryId"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.CASCADE  // Delete expenses when category is deleted
        )
    ]
)
data class Expense(
    @PrimaryKey(autoGenerate = true)
    val expenseId: Long = 0,

    // Date and Time fields
    val date: String,           // Store as String in format "yyyy-MM-dd"
    val startTime: String,      // Store as String in format "HH:mm"
    val endTime: String,        // Store as String in format "HH:mm"

    // Expense details
    val description: String,    // What was purchased?
    val amount: Double,         // How much was spent?

    // Foreign key linking to Category
    val categoryId: Long,       // References Category.categoryId

    // Optional: Photo path (bonus feature)
    val photoPath: String? = null,

    // Metadata
    val note: String? = null,   // Optional additional notes
    val createdAt: Long = System.currentTimeMillis()
)