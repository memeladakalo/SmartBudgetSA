package com.example.smartbudgetsa.utils;

/**
 * DateUtils - Helper functions for date formatting and manipulation
 * Using Object = singleton pattern - one instance shared globally
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\nJ\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\nJ\u0006\u0010\u0012\u001a\u00020\nJ\u0006\u0010\u0013\u001a\u00020\nJ\u0006\u0010\u0014\u001a\u00020\nJ\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u001c\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2 = {"Lcom/example/smartbudgetsa/utils/DateUtils;", "", "<init>", "()V", "dateFormatDB", "Ljava/text/SimpleDateFormat;", "dateFormatDisplay", "timeFormatDisplay", "dateTimeFormatDisplay", "formatDateForDisplay", "", "dateString", "getCurrentDateForDB", "getCurrentTime", "formatTimestamp", "timestamp", "", "getFirstDayOfCurrentMonth", "getLastDayOfCurrentMonth", "getFirstDayOfPreviousMonth", "getLastDayOfPreviousMonth", "isDateRangeValid", "", "startDate", "endDate", "parseDateToCalendar", "Ljava/util/Calendar;", "getMonthNameFromDate", "getYearFromDate", "app_debug"})
public final class DateUtils {
    @org.jetbrains.annotations.NotNull()
    private static final java.text.SimpleDateFormat dateFormatDB = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.text.SimpleDateFormat dateFormatDisplay = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.text.SimpleDateFormat timeFormatDisplay = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.text.SimpleDateFormat dateTimeFormatDisplay = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.example.smartbudgetsa.utils.DateUtils INSTANCE = null;
    
    private DateUtils() {
        super();
    }
    
    /**
     * Convert date string from DB format to display format
     * Example: "2024-01-15" -> "15/01/2024"
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String formatDateForDisplay(@org.jetbrains.annotations.NotNull()
    java.lang.String dateString) {
        return null;
    }
    
    /**
     * Get current date in DB format (yyyy-MM-dd)
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCurrentDateForDB() {
        return null;
    }
    
    /**
     * Get current time in display format (HH:mm)
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCurrentTime() {
        return null;
    }
    
    /**
     * Format timestamp to display date and time
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String formatTimestamp(long timestamp) {
        return null;
    }
    
    /**
     * Get first day of current month in DB format
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getFirstDayOfCurrentMonth() {
        return null;
    }
    
    /**
     * Get last day of current month in DB format
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLastDayOfCurrentMonth() {
        return null;
    }
    
    /**
     * Get first day of previous month in DB format
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getFirstDayOfPreviousMonth() {
        return null;
    }
    
    /**
     * Get last day of previous month in DB format
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLastDayOfPreviousMonth() {
        return null;
    }
    
    /**
     * Validate if start date is before or equal to end date
     */
    public final boolean isDateRangeValid(@org.jetbrains.annotations.NotNull()
    java.lang.String startDate, @org.jetbrains.annotations.NotNull()
    java.lang.String endDate) {
        return false;
    }
    
    /**
     * Parse date string to Calendar object
     */
    @org.jetbrains.annotations.Nullable()
    public final java.util.Calendar parseDateToCalendar(@org.jetbrains.annotations.NotNull()
    java.lang.String dateString) {
        return null;
    }
    
    /**
     * Get month name from date string
     * Example: "2024-01-15" -> "January"
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getMonthNameFromDate(@org.jetbrains.annotations.NotNull()
    java.lang.String dateString) {
        return null;
    }
    
    /**
     * Get year from date string
     * Example: "2024-01-15" -> "2024"
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getYearFromDate(@org.jetbrains.annotations.NotNull()
    java.lang.String dateString) {
        return null;
    }
}