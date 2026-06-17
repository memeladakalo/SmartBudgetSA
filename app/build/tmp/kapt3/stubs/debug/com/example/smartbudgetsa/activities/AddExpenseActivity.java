package com.example.smartbudgetsa.activities;

/**
 * AddExpenseActivity - Allows users to add a new expense
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020\u0015H\u0002J\u0012\u0010/\u001a\u00020,2\b\u00100\u001a\u0004\u0018\u000101H\u0014J\b\u00102\u001a\u00020,H\u0002J\b\u00103\u001a\u00020,H\u0002J\b\u00104\u001a\u00020,H\u0002J\b\u00105\u001a\u00020,H\u0002J\b\u00106\u001a\u00020,H\u0002J\b\u00107\u001a\u00020,H\u0002J\u0010\u00108\u001a\u00020,2\u0006\u00109\u001a\u00020:H\u0002J\b\u0010;\u001a\u00020,H\u0002J\b\u0010<\u001a\u00020,H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010$\u001a\n &*\u0004\u0018\u00010%0%X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\'\u001a\u00020(X\u0082D\u00a2\u0006\u0002\n\u0000R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001b0*X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006="}, d2 = {"Lcom/example/smartbudgetsa/activities/AddExpenseActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "toolbar", "Lcom/google/android/material/appbar/MaterialToolbar;", "btnSelectDate", "Lcom/google/android/material/button/MaterialButton;", "tvSelectedDate", "Lcom/google/android/material/textview/MaterialTextView;", "btnSelectStartTime", "btnSelectEndTime", "tvStartTime", "tvEndTime", "spinnerCategory", "Landroid/widget/Spinner;", "etDescription", "Lcom/google/android/material/textfield/TextInputEditText;", "etAmount", "btnSaveExpense", "ivPhotoPreview", "Landroid/widget/ImageView;", "btnUploadPhoto", "btnRemovePhoto", "database", "Lcom/example/smartbudgetsa/data/AppDatabase;", "selectedDate", "", "selectedStartTime", "selectedEndTime", "categoriesList", "", "Lcom/example/smartbudgetsa/data/Category;", "selectedPhotoUri", "Landroid/net/Uri;", "savedPhotoPath", "calendar", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "PERMISSION_REQUEST_CODE", "", "photoPickerLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "loadImageToImageView", "", "uri", "imageView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "initializeViews", "initializePhotoViews", "setupToolbar", "setupClickListeners", "checkPermissionAndPickPhoto", "showDatePicker", "showTimePicker", "isStartTime", "", "loadCategories", "saveExpense", "app_debug"})
public final class AddExpenseActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.google.android.material.appbar.MaterialToolbar toolbar;
    private com.google.android.material.button.MaterialButton btnSelectDate;
    private com.google.android.material.textview.MaterialTextView tvSelectedDate;
    private com.google.android.material.button.MaterialButton btnSelectStartTime;
    private com.google.android.material.button.MaterialButton btnSelectEndTime;
    private com.google.android.material.textview.MaterialTextView tvStartTime;
    private com.google.android.material.textview.MaterialTextView tvEndTime;
    private android.widget.Spinner spinnerCategory;
    private com.google.android.material.textfield.TextInputEditText etDescription;
    private com.google.android.material.textfield.TextInputEditText etAmount;
    private com.google.android.material.button.MaterialButton btnSaveExpense;
    private android.widget.ImageView ivPhotoPreview;
    private com.google.android.material.button.MaterialButton btnUploadPhoto;
    private com.google.android.material.button.MaterialButton btnRemovePhoto;
    private com.example.smartbudgetsa.data.AppDatabase database;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String selectedDate = "";
    @org.jetbrains.annotations.NotNull()
    private java.lang.String selectedStartTime = "";
    @org.jetbrains.annotations.NotNull()
    private java.lang.String selectedEndTime = "";
    @org.jetbrains.annotations.NotNull()
    private java.util.List<com.example.smartbudgetsa.data.Category> categoriesList;
    @org.jetbrains.annotations.Nullable()
    private android.net.Uri selectedPhotoUri;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String savedPhotoPath;
    private final java.util.Calendar calendar = null;
    private final int PERMISSION_REQUEST_CODE = 100;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String> photoPickerLauncher = null;
    
    public AddExpenseActivity() {
        super();
    }
    
    private final void loadImageToImageView(android.net.Uri uri, android.widget.ImageView imageView) {
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void initializeViews() {
    }
    
    private final void initializePhotoViews() {
    }
    
    private final void setupToolbar() {
    }
    
    private final void setupClickListeners() {
    }
    
    private final void checkPermissionAndPickPhoto() {
    }
    
    private final void showDatePicker() {
    }
    
    private final void showTimePicker(boolean isStartTime) {
    }
    
    private final void loadCategories() {
    }
    
    private final void saveExpense() {
    }
}