package com.example.smartbudgetsa.data

import androidx.room.*

/**
 * BudgetGoalDao - Database operations for budget goals
 */
@Dao
interface BudgetGoalDao {

    // Insert or replace budget goal (if exists, replace it)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBudgetGoal(budgetGoal: BudgetGoal)

    // Get the single budget goal (id = 1)
    @Query("SELECT * FROM budget_goals WHERE id = 1")
    suspend fun getBudgetGoal(): BudgetGoal?

    // Check if a budget goal exists
    @Query("SELECT COUNT(*) FROM budget_goals WHERE id = 1")
    suspend fun hasBudgetGoal(): Int

    // Update budget goal
    @Update
    suspend fun updateBudgetGoal(budgetGoal: BudgetGoal)

    // Delete budget goal (optional)
    @Query("DELETE FROM budget_goals WHERE id = 1")
    suspend fun deleteBudgetGoal()
}