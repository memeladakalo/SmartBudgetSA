package com.example.smartbudgetsa.data;

/**
 * Data Access Object for Expense operations
 * Handles all database operations related to expenses
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\u001c\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\b2\u0006\u0010\u000b\u001a\u00020\u0003H\'J$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u0010J(\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u0013J \u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u0010J\u000e\u0010\u0015\u001a\u00020\u0016H\u00a7@\u00a2\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\t0\b2\b\b\u0002\u0010\u001a\u001a\u00020\u0016H\'J$\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u0010J$\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u0010J\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001f\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010#\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010$\u001a\u00020\"H\u00a7@\u00a2\u0006\u0002\u0010\u0017\u00a8\u0006%\u00c0\u0006\u0003"}, d2 = {"Lcom/example/smartbudgetsa/data/ExpenseDao;", "", "insertExpense", "", "expense", "Lcom/example/smartbudgetsa/data/Expense;", "(Lcom/example/smartbudgetsa/data/Expense;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllExpenses", "Lkotlinx/coroutines/flow/Flow;", "", "getExpensesByCategory", "categoryId", "getExpensesBetweenDates", "startDate", "", "endDate", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTotalSpendingByCategory", "", "(JLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTotalSpendingBetweenDates", "getExpenseCount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecentExpensesWithCategory", "Lcom/example/smartbudgetsa/models/ExpenseWithCategory;", "limit", "getExpensesBetweenDatesWithCategory", "getCategoryTotalsBetweenDates", "Lcom/example/smartbudgetsa/models/CategoryTotal;", "getExpenseWithCategoryById", "expenseId", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateExpense", "", "deleteExpense", "deleteAllExpenses", "app_debug"})
@androidx.room.Dao()
public abstract interface ExpenseDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertExpense(@org.jetbrains.annotations.NotNull()
    com.example.smartbudgetsa.data.Expense expense, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM expenses ORDER BY date DESC, startTime DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.smartbudgetsa.data.Expense>> getAllExpenses();
    
    @androidx.room.Query(value = "SELECT * FROM expenses WHERE categoryId = :categoryId ORDER BY date DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.smartbudgetsa.data.Expense>> getExpensesByCategory(long categoryId);
    
    @androidx.room.Query(value = "SELECT * FROM expenses WHERE date BETWEEN :startDate AND :endDate ORDER BY date DESC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getExpensesBetweenDates(@org.jetbrains.annotations.NotNull()
    java.lang.String startDate, @org.jetbrains.annotations.NotNull()
    java.lang.String endDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.smartbudgetsa.data.Expense>> $completion);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM expenses WHERE categoryId = :categoryId AND date BETWEEN :startDate AND :endDate")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTotalSpendingByCategory(long categoryId, @org.jetbrains.annotations.NotNull()
    java.lang.String startDate, @org.jetbrains.annotations.NotNull()
    java.lang.String endDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM expenses WHERE date BETWEEN :startDate AND :endDate")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTotalSpendingBetweenDates(@org.jetbrains.annotations.NotNull()
    java.lang.String startDate, @org.jetbrains.annotations.NotNull()
    java.lang.String endDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM expenses")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getExpenseCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "\n        SELECT e.*, c.categoryName \n        FROM expenses e \n        INNER JOIN categories c ON e.categoryId = c.categoryId \n        ORDER BY e.date DESC, e.startTime DESC\n        LIMIT :limit\n    ")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.smartbudgetsa.models.ExpenseWithCategory>> getRecentExpensesWithCategory(int limit);
    
    @androidx.room.Query(value = "\n        SELECT e.*, c.categoryName \n        FROM expenses e \n        INNER JOIN categories c ON e.categoryId = c.categoryId \n        WHERE e.date BETWEEN :startDate AND :endDate\n        ORDER BY e.date DESC, e.startTime DESC\n    ")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getExpensesBetweenDatesWithCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String startDate, @org.jetbrains.annotations.NotNull()
    java.lang.String endDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.smartbudgetsa.models.ExpenseWithCategory>> $completion);
    
    @androidx.room.Query(value = "\n        SELECT \n            c.categoryId,\n            c.categoryName,\n            CAST(COALESCE(SUM(e.amount), 0.0) AS DOUBLE) as totalAmount\n        FROM categories c\n        LEFT JOIN expenses e ON c.categoryId = e.categoryId \n            AND e.date BETWEEN :startDate AND :endDate\n        GROUP BY c.categoryId, c.categoryName\n        ORDER BY totalAmount DESC\n    ")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCategoryTotalsBetweenDates(@org.jetbrains.annotations.NotNull()
    java.lang.String startDate, @org.jetbrains.annotations.NotNull()
    java.lang.String endDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.smartbudgetsa.models.CategoryTotal>> $completion);
    
    @androidx.room.Query(value = "\n        SELECT e.*, c.categoryName \n        FROM expenses e \n        INNER JOIN categories c ON e.categoryId = c.categoryId \n        WHERE e.expenseId = :expenseId\n    ")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getExpenseWithCategoryById(long expenseId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.smartbudgetsa.models.ExpenseWithCategory> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateExpense(@org.jetbrains.annotations.NotNull()
    com.example.smartbudgetsa.data.Expense expense, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteExpense(@org.jetbrains.annotations.NotNull()
    com.example.smartbudgetsa.data.Expense expense, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM expenses")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteAllExpenses(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Data Access Object for Expense operations
     * Handles all database operations related to expenses
     */
    @kotlin.Metadata(mv = {2, 2, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}