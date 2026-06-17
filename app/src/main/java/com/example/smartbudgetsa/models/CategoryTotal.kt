package com.example.smartbudgetsa.models

/**
 * CategoryTotal - Holds total amount spent per category
 * Used for reports and analytics
 */
data class CategoryTotal(
    val categoryId: Long,
    val categoryName: String,
    val totalAmount: Double = 0.0
)
