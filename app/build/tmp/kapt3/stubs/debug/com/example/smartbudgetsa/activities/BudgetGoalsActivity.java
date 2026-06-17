package com.example.smartbudgetsa.activities;

/**
 * BudgetGoalsActivity - Allows users to set monthly budget goals
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014J\b\u0010\u001f\u001a\u00020\u001cH\u0002J\b\u0010 \u001a\u00020\u001cH\u0002J\b\u0010!\u001a\u00020\u001cH\u0002J\b\u0010\"\u001a\u00020\u001cH\u0002J\b\u0010#\u001a\u00020\u001cH\u0002J \u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020&2\u0006\u0010\'\u001a\u00020&2\u0006\u0010(\u001a\u00020&H\u0002J\b\u0010)\u001a\u00020\u001cH\u0002J\b\u0010*\u001a\u00020\u001cH\u0002J\b\u0010+\u001a\u00020\u001cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n \u001a*\u0004\u0018\u00010\u00190\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006,"}, d2 = {"Lcom/example/smartbudgetsa/activities/BudgetGoalsActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "toolbar", "Lcom/google/android/material/appbar/MaterialToolbar;", "etMinimumAmount", "Lcom/google/android/material/textfield/TextInputEditText;", "etMaximumAmount", "seekBarMaxAmount", "Landroid/widget/SeekBar;", "tvSeekBarValue", "Lcom/google/android/material/textview/MaterialTextView;", "btnSaveGoals", "Lcom/google/android/material/button/MaterialButton;", "progressBudget", "Landroid/widget/ProgressBar;", "tvCurrentSpending", "Landroid/widget/TextView;", "tvBudgetFeedback", "tvGoalAnalysis", "tvBadge", "database", "Lcom/example/smartbudgetsa/data/AppDatabase;", "currencyFormat", "Ljava/text/NumberFormat;", "kotlin.jvm.PlatformType", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initializeViews", "setupToolbar", "setupSeekBar", "loadGoals", "loadMonthlyProgress", "updateBudgetProgress", "totalSpent", "", "minGoal", "maxGoal", "checkBadges", "setupSaveButton", "saveGoals", "app_debug"})
public final class BudgetGoalsActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.google.android.material.appbar.MaterialToolbar toolbar;
    private com.google.android.material.textfield.TextInputEditText etMinimumAmount;
    private com.google.android.material.textfield.TextInputEditText etMaximumAmount;
    private android.widget.SeekBar seekBarMaxAmount;
    private com.google.android.material.textview.MaterialTextView tvSeekBarValue;
    private com.google.android.material.button.MaterialButton btnSaveGoals;
    private android.widget.ProgressBar progressBudget;
    private android.widget.TextView tvCurrentSpending;
    private android.widget.TextView tvBudgetFeedback;
    private android.widget.TextView tvGoalAnalysis;
    private android.widget.TextView tvBadge;
    private com.example.smartbudgetsa.data.AppDatabase database;
    private final java.text.NumberFormat currencyFormat = null;
    
    public BudgetGoalsActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void initializeViews() {
    }
    
    private final void setupToolbar() {
    }
    
    private final void setupSeekBar() {
    }
    
    private final void loadGoals() {
    }
    
    private final void loadMonthlyProgress() {
    }
    
    private final void updateBudgetProgress(double totalSpent, double minGoal, double maxGoal) {
    }
    
    private final void checkBadges() {
    }
    
    private final void setupSaveButton() {
    }
    
    private final void saveGoals() {
    }
}