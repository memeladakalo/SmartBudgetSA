package com.example.smartbudgetsa.models

import androidx.room.Embedded
import com.example.smartbudgetsa.data.Expense

/**
 * Model used when joining Expense and Category tables
 * Contains all Expense fields plus the category name
 */
data class ExpenseWithCategory(

    @Embedded
    val expense: Expense,

    val categoryName: String
)