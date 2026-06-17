package com.example.smartbudgetsa.activities;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u0014H\u0002J\b\u0010\u0018\u001a\u00020\u0014H\u0002J\b\u0010\u0019\u001a\u00020\u0014H\u0002J\b\u0010\u001a\u001a\u00020\u0014H\u0002J\b\u0010\u001b\u001a\u00020\u0014H\u0002J\u0016\u0010\u001c\u001a\u00020\u00142\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2 = {"Lcom/example/smartbudgetsa/activities/ManageCategoriesActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "toolbar", "Lcom/google/android/material/appbar/MaterialToolbar;", "etCategoryName", "Lcom/google/android/material/textfield/TextInputEditText;", "btnAddCategory", "Lcom/google/android/material/button/MaterialButton;", "rvCategories", "Landroidx/recyclerview/widget/RecyclerView;", "tvCategoryCount", "Landroid/widget/TextView;", "tvCategoryBadge", "emptyView", "Landroid/view/View;", "database", "Lcom/example/smartbudgetsa/data/AppDatabase;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initializeViews", "setupToolbar", "setupRecyclerView", "addCategory", "loadCategories", "updateCategoryStatistics", "categories", "", "Lcom/example/smartbudgetsa/data/Category;", "app_debug"})
public final class ManageCategoriesActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.google.android.material.appbar.MaterialToolbar toolbar;
    private com.google.android.material.textfield.TextInputEditText etCategoryName;
    private com.google.android.material.button.MaterialButton btnAddCategory;
    private androidx.recyclerview.widget.RecyclerView rvCategories;
    private android.widget.TextView tvCategoryCount;
    private android.widget.TextView tvCategoryBadge;
    private android.view.View emptyView;
    private com.example.smartbudgetsa.data.AppDatabase database;
    
    public ManageCategoriesActivity() {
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
    
    private final void setupRecyclerView() {
    }
    
    private final void addCategory() {
    }
    
    private final void loadCategories() {
    }
    
    private final void updateCategoryStatistics(java.util.List<com.example.smartbudgetsa.data.Category> categories) {
    }
}