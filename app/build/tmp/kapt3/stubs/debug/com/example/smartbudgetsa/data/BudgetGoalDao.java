package com.example.smartbudgetsa.data;

/**
 * BudgetGoalDao - Database operations for budget goals
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\f\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\b\u00a8\u0006\r\u00c0\u0006\u0003"}, d2 = {"Lcom/example/smartbudgetsa/data/BudgetGoalDao;", "", "insertBudgetGoal", "", "budgetGoal", "Lcom/example/smartbudgetsa/data/BudgetGoal;", "(Lcom/example/smartbudgetsa/data/BudgetGoal;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBudgetGoal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasBudgetGoal", "", "updateBudgetGoal", "deleteBudgetGoal", "app_debug"})
@androidx.room.Dao()
public abstract interface BudgetGoalDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertBudgetGoal(@org.jetbrains.annotations.NotNull()
    com.example.smartbudgetsa.data.BudgetGoal budgetGoal, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM budget_goals WHERE id = 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getBudgetGoal(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.smartbudgetsa.data.BudgetGoal> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM budget_goals WHERE id = 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object hasBudgetGoal(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateBudgetGoal(@org.jetbrains.annotations.NotNull()
    com.example.smartbudgetsa.data.BudgetGoal budgetGoal, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM budget_goals WHERE id = 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteBudgetGoal(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}