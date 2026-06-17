package com.example.smartbudgetsa.utils;

/**
 * ValidationUtils - Helper functions for input validation
 * Using Object = singleton pattern - one instance shared globally
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\f\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0007J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0007J\u0016\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0007J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0007J\u0006\u0010\u001a\u001a\u00020\u0007J\u0016\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007J\u000e\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0007J\u0006\u0010\u001f\u001a\u00020\u0007\u00a8\u0006 "}, d2 = {"Lcom/example/smartbudgetsa/utils/ValidationUtils;", "", "<init>", "()V", "isEmpty", "", "text", "", "isEditTextEmpty", "editText", "Lcom/google/android/material/textfield/TextInputEditText;", "errorMessage", "isValidEmail", "email", "isValidPassword", "password", "isValidNumber", "numberText", "isValidRange", "minimum", "", "maximum", "isValidDate", "dateString", "isValidTime", "timeString", "getPasswordErrorMessage", "doPasswordsMatch", "confirmPassword", "isValidUsername", "username", "getUsernameErrorMessage", "app_debug"})
public final class ValidationUtils {
    @org.jetbrains.annotations.NotNull()
    public static final com.example.smartbudgetsa.utils.ValidationUtils INSTANCE = null;
    
    private ValidationUtils() {
        super();
    }
    
    /**
     * Check if a string is empty or null
     */
    public final boolean isEmpty(@org.jetbrains.annotations.Nullable()
    java.lang.String text) {
        return false;
    }
    
    /**
     * Check if EditText is empty and show error if needed
     * @return true if empty, false if not empty
     */
    public final boolean isEditTextEmpty(@org.jetbrains.annotations.NotNull()
    com.google.android.material.textfield.TextInputEditText editText, @org.jetbrains.annotations.NotNull()
    java.lang.String errorMessage) {
        return false;
    }
    
    /**
     * Validate email format
     */
    public final boolean isValidEmail(@org.jetbrains.annotations.NotNull()
    java.lang.String email) {
        return false;
    }
    
    /**
     * Validate password strength
     * Requirements: at least 8 characters, one uppercase, one lowercase
     */
    public final boolean isValidPassword(@org.jetbrains.annotations.NotNull()
    java.lang.String password) {
        return false;
    }
    
    /**
     * Validate numeric value (for amounts)
     */
    public final boolean isValidNumber(@org.jetbrains.annotations.NotNull()
    java.lang.String numberText) {
        return false;
    }
    
    /**
     * Validate that minimum is less than maximum
     */
    public final boolean isValidRange(double minimum, double maximum) {
        return false;
    }
    
    /**
     * Validate date format (yyyy-MM-dd)
     */
    public final boolean isValidDate(@org.jetbrains.annotations.NotNull()
    java.lang.String dateString) {
        return false;
    }
    
    /**
     * Validate time format (HH:mm)
     */
    public final boolean isValidTime(@org.jetbrains.annotations.NotNull()
    java.lang.String timeString) {
        return false;
    }
    
    /**
     * Get validation error message for password
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getPasswordErrorMessage() {
        return null;
    }
    
    /**
     * Check if two passwords match
     */
    public final boolean doPasswordsMatch(@org.jetbrains.annotations.NotNull()
    java.lang.String password, @org.jetbrains.annotations.NotNull()
    java.lang.String confirmPassword) {
        return false;
    }
    
    /**
     * Validate username (no spaces, at least 3 characters)
     */
    public final boolean isValidUsername(@org.jetbrains.annotations.NotNull()
    java.lang.String username) {
        return false;
    }
    
    /**
     * Get username validation message
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getUsernameErrorMessage() {
        return null;
    }
}