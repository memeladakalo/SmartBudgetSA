package com.example.smartbudgetsa.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import com.example.smartbudgetsa.models.ExpenseWithCategory
import com.example.smartbudgetsa.models.CategoryTotal

/**
 * Data Access Object for Expense operations
 * Handles all database operations related to expenses
 */
@Dao
interface ExpenseDao {

    // Insert a new expense
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExpense(expense: Expense): Long

    // Get all expenses (sorted by date, newest first)
    @Query("SELECT * FROM expenses ORDER BY date DESC, startTime DESC")
    fun getAllExpenses(): Flow<List<Expense>>

    // Get expenses for a specific category
    @Query("SELECT * FROM expenses WHERE categoryId = :categoryId ORDER BY date DESC")
    fun getExpensesByCategory(categoryId: Long): Flow<List<Expense>>

    // Get expenses within a date range (e.g., for monthly report)
    @Query("SELECT * FROM expenses WHERE date BETWEEN :startDate AND :endDate ORDER BY date DESC")
    suspend fun getExpensesBetweenDates(startDate: String, endDate: String): List<Expense>

    // Get total spending for a specific category in a date range
    @Query("SELECT SUM(amount) FROM expenses WHERE categoryId = :categoryId AND date BETWEEN :startDate AND :endDate")
    suspend fun getTotalSpendingByCategory(categoryId: Long, startDate: String, endDate: String): Double?

    // Get total spending across all categories between dates
    @Query("SELECT SUM(amount) FROM expenses WHERE date BETWEEN :startDate AND :endDate")
    suspend fun getTotalSpendingBetweenDates(startDate: String, endDate: String): Double?

    @Query("SELECT COUNT(*) FROM expenses")
    suspend fun getExpenseCount(): Int

    // Get all expenses with category names (JOIN query for dashboard) - LIMITED
    @Query("""
        SELECT e.*, c.categoryName 
        FROM expenses e 
        INNER JOIN categories c ON e.categoryId = c.categoryId 
        ORDER BY e.date DESC, e.startTime DESC
        LIMIT :limit
    """)
    fun getRecentExpensesWithCategory(limit: Int = 20): Flow<List<ExpenseWithCategory>>

    // NEW: Get expenses between dates with category names (for ViewExpensesActivity)
    @Query("""
        SELECT e.*, c.categoryName 
        FROM expenses e 
        INNER JOIN categories c ON e.categoryId = c.categoryId 
        WHERE e.date BETWEEN :startDate AND :endDate
        ORDER BY e.date DESC, e.startTime DESC
    """)
    suspend fun getExpensesBetweenDatesWithCategory(
        startDate: String,
        endDate: String
    ): List<ExpenseWithCategory>

    // NEW: Get total spending per category between dates (for CategoryTotalsActivity)
    @Query("""
        SELECT 
            c.categoryId,
            c.categoryName,
            CAST(COALESCE(SUM(e.amount), 0.0) AS DOUBLE) as totalAmount
        FROM categories c
        LEFT JOIN expenses e ON c.categoryId = e.categoryId 
            AND e.date BETWEEN :startDate AND :endDate
        GROUP BY c.categoryId, c.categoryName
        ORDER BY totalAmount DESC
    """)
    suspend fun getCategoryTotalsBetweenDates(
        startDate: String,
        endDate: String
    ): List<CategoryTotal>

    // NEW: Get single expense with category by ID (for viewing details)
    @Query("""
        SELECT e.*, c.categoryName 
        FROM expenses e 
        INNER JOIN categories c ON e.categoryId = c.categoryId 
        WHERE e.expenseId = :expenseId
    """)
    suspend fun getExpenseWithCategoryById(expenseId: Long): ExpenseWithCategory?

    @Query("""
        SELECT SUM(amount)
        FROM expenses
        WHERE expenseDate BETWEEN :startDate AND :endDate
    """)
    suspend fun getTotalSpendingBetweenDates(
    startDate: String,
    endDate: String
    ): Double?



    // Update an expense
    @Update
    suspend fun updateExpense(expense: Expense)

    // Delete an expense
    @Delete
    suspend fun deleteExpense(expense: Expense)

    // Delete all expenses
    @Query("DELETE FROM expenses")
    suspend fun deleteAllExpenses()

    
}
