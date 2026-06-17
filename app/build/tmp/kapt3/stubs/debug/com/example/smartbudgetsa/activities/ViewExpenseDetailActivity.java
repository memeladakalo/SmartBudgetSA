package com.example.smartbudgetsa.activities;

/**
 * ViewExpenseDetailActivity - Shows detailed view of an expense
 * Includes full photo viewing capability
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u0013R\u0016\u0010\u0014\u001a\n \u0016*\u0004\u0018\u00010\u00150\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/example/smartbudgetsa/activities/ViewExpenseDetailActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "toolbar", "Lcom/google/android/material/appbar/MaterialToolbar;", "cardPhoto", "Lcom/google/android/material/card/MaterialCardView;", "ivExpensePhoto", "Landroid/widget/ImageView;", "btnViewFullPhoto", "Lcom/google/android/material/button/MaterialButton;", "tvCategory", "Lcom/google/android/material/textview/MaterialTextView;", "tvAmount", "tvDescription", "tvDateTime", "expenseWithCategory", "error/NonExistentClass", "Lerror/NonExistentClass;", "currencyFormat", "Ljava/text/NumberFormat;", "kotlin.jvm.PlatformType", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "app_debug"})
public final class ViewExpenseDetailActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.google.android.material.appbar.MaterialToolbar toolbar;
    private com.google.android.material.card.MaterialCardView cardPhoto;
    private android.widget.ImageView ivExpensePhoto;
    private com.google.android.material.button.MaterialButton btnViewFullPhoto;
    private com.google.android.material.textview.MaterialTextView tvCategory;
    private com.google.android.material.textview.MaterialTextView tvAmount;
    private com.google.android.material.textview.MaterialTextView tvDescription;
    private com.google.android.material.textview.MaterialTextView tvDateTime;
    @org.jetbrains.annotations.Nullable()
    private error.NonExistentClass expenseWithCategory;
    private final java.text.NumberFormat currencyFormat = null;
    
    public ViewExpenseDetailActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
}