package com.example.smartbudgetsa.activities;

/**
 * CategoryActivity - Allows users to create and manage expense categories
 * Features:
 * - Add new categories
 * - View list of existing categories
 * - Delete categories
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u000fH\u0002J\b\u0010\u0013\u001a\u00020\u000fH\u0002J\b\u0010\u0014\u001a\u00020\u000fH\u0002J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u000fH\u0002J\u0010\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\rH\u0002R\u0010\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2 = {"Lcom/example/smartbudgetsa/activities/CategoryActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "binding", "error/NonExistentClass", "Lerror/NonExistentClass;", "database", "Lcom/example/smartbudgetsa/data/AppDatabase;", "categoryAdapter", "Lcom/example/smartbudgetsa/adapters/CategoryAdapter;", "categoriesList", "", "Lcom/example/smartbudgetsa/data/Category;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setupToolbar", "setupRecyclerView", "observeCategories", "updateBadge", "count", "", "addCategory", "deleteCategory", "category", "app_debug"})
public final class CategoryActivity extends androidx.appcompat.app.AppCompatActivity {
    private error.NonExistentClass binding;
    private com.example.smartbudgetsa.data.AppDatabase database;
    private com.example.smartbudgetsa.adapters.CategoryAdapter categoryAdapter;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<com.example.smartbudgetsa.data.Category> categoriesList;
    
    public CategoryActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupToolbar() {
    }
    
    private final void setupRecyclerView() {
    }
    
    private final void observeCategories() {
    }
    
    private final void updateBadge(int count) {
    }
    
    private final void addCategory() {
    }
    
    private final void deleteCategory(com.example.smartbudgetsa.data.Category category) {
    }
}