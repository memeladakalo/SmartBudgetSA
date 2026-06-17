package com.example.smartbudgetsa.utils

import java.text.SimpleDateFormat
import java.util.*

/**
 * DateUtils - Helper functions for date formatting and manipulation
 * Using Object = singleton pattern - one instance shared globally
 */
object DateUtils {

    // Date formatters
    private val dateFormatDB = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    private val dateFormatDisplay = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    private val timeFormatDisplay = SimpleDateFormat("HH:mm", Locale.getDefault())
    private val dateTimeFormatDisplay = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())

    /**
     * Convert date string from DB format to display format
     * Example: "2024-01-15" -> "15/01/2024"
     */
    fun formatDateForDisplay(dateString: String): String {
        return try {
            val date = dateFormatDB.parse(dateString)
            dateFormatDisplay.format(date ?: Date())
        } catch (e: Exception) {
            dateString
        }
    }

    /**
     * Get current date in DB format (yyyy-MM-dd)
     */
    fun getCurrentDateForDB(): String {
        return dateFormatDB.format(Date())
    }

    /**
     * Get current time in display format (HH:mm)
     */
    fun getCurrentTime(): String {
        return timeFormatDisplay.format(Date())
    }

    /**
     * Format timestamp to display date and time
     */
    fun formatTimestamp(timestamp: Long): String {
        return try {
            val date = Date(timestamp)
            dateTimeFormatDisplay.format(date)
        } catch (e: Exception) {
            timestamp.toString()
        }
    }

    /**
     * Get first day of current month in DB format
     */
    fun getFirstDayOfCurrentMonth(): String {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.DAY_OF_MONTH, 1)
        return dateFormatDB.format(calendar.time)
    }

    /**
     * Get last day of current month in DB format
     */
    fun getLastDayOfCurrentMonth(): String {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH))
        return dateFormatDB.format(calendar.time)
    }

    /**
     * Get first day of previous month in DB format
     */
    fun getFirstDayOfPreviousMonth(): String {
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.MONTH, -1)
        calendar.set(Calendar.DAY_OF_MONTH, 1)
        return dateFormatDB.format(calendar.time)
    }

    /**
     * Get last day of previous month in DB format
     */
    fun getLastDayOfPreviousMonth(): String {
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.MONTH, -1)
        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH))
        return dateFormatDB.format(calendar.time)
    }

    /**
     * Validate if start date is before or equal to end date
     */
    fun isDateRangeValid(startDate: String, endDate: String): Boolean {
        return try {
            val start = dateFormatDB.parse(startDate)
            val end = dateFormatDB.parse(endDate)
            start != null && end != null && !start.after(end)
        } catch (e: Exception) {
            false
        }
    }

    /**
     * Parse date string to Calendar object
     */
    fun parseDateToCalendar(dateString: String): Calendar? {
        return try {
            val date = dateFormatDB.parse(dateString)
            val calendar = Calendar.getInstance()
            calendar.time = date ?: return null
            calendar
        } catch (e: Exception) {
            null
        }
    }

    /**
     * Get month name from date string
     * Example: "2024-01-15" -> "January"
     */
    fun getMonthNameFromDate(dateString: String): String {
        return try {
            val date = dateFormatDB.parse(dateString)
            val monthFormat = SimpleDateFormat("MMMM", Locale.getDefault())
            monthFormat.format(date ?: Date())
        } catch (e: Exception) {
            ""
        }
    }

    /**
     * Get year from date string
     * Example: "2024-01-15" -> "2024"
     */
    fun getYearFromDate(dateString: String): String {
        return try {
            val date = dateFormatDB.parse(dateString)
            val yearFormat = SimpleDateFormat("yyyy", Locale.getDefault())
            yearFormat.format(date ?: Date())
        } catch (e: Exception) {
            ""
        }
    }
}