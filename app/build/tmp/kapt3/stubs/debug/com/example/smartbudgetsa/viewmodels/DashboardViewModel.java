package com.example.smartbudgetsa.viewmodels;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0013"}, d2 = {"Lcom/example/smartbudgetsa/viewmodels/DashboardViewModel;", "Landroidx/lifecycle/ViewModel;", "expenseDao", "Lcom/example/smartbudgetsa/data/ExpenseDao;", "<init>", "(Lcom/example/smartbudgetsa/data/ExpenseDao;)V", "recentExpenses", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/example/smartbudgetsa/models/ExpenseWithCategory;", "getRecentExpenses", "()Lkotlinx/coroutines/flow/StateFlow;", "getExpenseCount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteExpense", "", "expense", "Lcom/example/smartbudgetsa/data/Expense;", "app_debug"})
public final class DashboardViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.smartbudgetsa.data.ExpenseDao expenseDao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.smartbudgetsa.models.ExpenseWithCategory>> recentExpenses = null;
    
    public DashboardViewModel(@org.jetbrains.annotations.NotNull()
    com.example.smartbudgetsa.data.ExpenseDao expenseDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.smartbudgetsa.models.ExpenseWithCategory>> getRecentExpenses() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getExpenseCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
    
    public final void deleteExpense(@org.jetbrains.annotations.NotNull()
    com.example.smartbudgetsa.data.Expense expense) {
    }
}