package com.example.smartbudgetsa.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.smartbudgetsa.models.Badge
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * AppDatabase - Main database class for SmartBudget SA
 * Updated to include Category, Expense, BudgetGoal, and Badge tables
 */
@Database(
    entities = [User::class, Category::class, Expense::class, BudgetGoal::class, Badge::class],
    version = 5,  // Incremented version because we added Badge entity
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun categoryDao(): CategoryDao
    abstract fun expenseDao(): ExpenseDao
    abstract fun budgetGoalDao(): BudgetGoalDao
    abstract fun badgeDao(): BadgeDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "smartbudget_database"
                )
                    .fallbackToDestructiveMigration()  // Resets DB on schema change
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }

        /**
         * Database callback to pre-populate sample categories and badges
         */
        private class DatabaseCallback : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        // Pre-populate with default categories
                        val defaultCategories = listOf(
                            Category(categoryName = "🍔 Food", createdAt = System.currentTimeMillis()),
                            Category(categoryName = "🚗 Transport", createdAt = System.currentTimeMillis()),
                            Category(categoryName = "🎬 Entertainment", createdAt = System.currentTimeMillis()),
                            Category(categoryName = "🏠 Bills", createdAt = System.currentTimeMillis()),
                            Category(categoryName = "🛍️ Shopping", createdAt = System.currentTimeMillis()),
                            Category(categoryName = "💊 Health", createdAt = System.currentTimeMillis()),
                            Category(categoryName = "📚 Education", createdAt = System.currentTimeMillis()),
                            Category(categoryName = "✈️ Travel", createdAt = System.currentTimeMillis())
                        )

                        for (category in defaultCategories) {
                            database.categoryDao().insertCategory(category)
                        }

                        // Pre-populate with default badges
                        val defaultBadges = listOf(
                            Badge(name = "First Expense", description = "Logged your first expense!", isUnlocked = false),
                            Badge(name = "Saver", description = "Stayed under budget for a month!", isUnlocked = false),
                            Badge(name = "Planner", description = "Created your first budget goal!", isUnlocked = false)
                        )
                        for (badge in defaultBadges) {
                            database.badgeDao().insertBadge(badge)
                        }
                    }
                }
            }
        }
    }
}
