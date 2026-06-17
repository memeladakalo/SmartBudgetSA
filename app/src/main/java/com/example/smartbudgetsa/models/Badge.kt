package com.example.smartbudgetsa.models

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entity representing an achievement badge earned by the user.
 */
@Entity(tableName = "badges")
data class Badge(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val description: String,
    val isUnlocked: Boolean = false,
    val iconResId: Int? = null
)
