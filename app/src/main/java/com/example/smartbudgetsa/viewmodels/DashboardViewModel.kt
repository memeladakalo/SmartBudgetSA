package com.example.smartbudgetsa.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smartbudgetsa.data.Expense
import com.example.smartbudgetsa.data.ExpenseDao
import com.example.smartbudgetsa.models.ExpenseWithCategory
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DashboardViewModel(private val expenseDao: ExpenseDao) : ViewModel() {

    val recentExpenses: StateFlow<List<ExpenseWithCategory>> = expenseDao
        .getRecentExpensesWithCategory(20)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    suspend fun getExpenseCount(): Int {
        return expenseDao.getExpenseCount()
    }

    fun deleteExpense(expense: Expense) {
        viewModelScope.launch {
            expenseDao.deleteExpense(expense)
        }
    }
}
