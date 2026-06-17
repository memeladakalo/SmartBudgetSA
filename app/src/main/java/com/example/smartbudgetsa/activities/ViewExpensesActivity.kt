package com.example.smartbudgetsa.activities

import android.app.DatePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.smartbudgetsa.R
import com.example.smartbudgetsa.adapters.ExpenseFilterAdapter
import com.example.smartbudgetsa.data.AppDatabase
import com.example.smartbudgetsa.models.ExpenseWithCategory
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.textview.MaterialTextView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.*

/**
 * ViewExpensesActivity - Allows users to view expenses within a date range
 * Features:
 * - Select start and end dates
 * - Filter expenses between selected dates
 * - Display list with category, amount, description, time
 * - View photo if expense has one
 */
class ViewExpensesActivity : AppCompatActivity() {

    // UI Components
    private lateinit var toolbar: MaterialToolbar
    private lateinit var btnStartDate: MaterialButton
    private lateinit var btnEndDate: MaterialButton
    private lateinit var tvStartDate: MaterialTextView
    private lateinit var tvEndDate: MaterialTextView
    private lateinit var btnFilter: MaterialButton
    private lateinit var tvResultsSummary: TextView
    private lateinit var rvExpenses: RecyclerView
    private lateinit var emptyView: LinearLayout

    // Adapter
    private lateinit var expenseAdapter: ExpenseFilterAdapter
    private var expensesList = mutableListOf<ExpenseWithCategory>()

    // Database
    private lateinit var database: AppDatabase

    // Date variables
    private var selectedStartDate: String = ""
    private var selectedEndDate: String = ""
    private val calendar = Calendar.getInstance()
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    private val displayDateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    private val currencyFormat = NumberFormat.getCurrencyInstance(Locale.US)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_expenses)

        database = AppDatabase.getInstance(this)
        initializeViews()
        setupToolbar()
        setupClickListeners()
        setupRecyclerView()
    }

    private fun initializeViews() {
        toolbar = findViewById(R.id.toolbar)
        btnStartDate = findViewById(R.id.btnStartDate)
        btnEndDate = findViewById(R.id.btnEndDate)
        tvStartDate = findViewById(R.id.tvStartDate)
        tvEndDate = findViewById(R.id.tvEndDate)
        btnFilter = findViewById(R.id.btnFilter)
        tvResultsSummary = findViewById(R.id.tvResultsSummary)
        rvExpenses = findViewById(R.id.rvExpenses)
        emptyView = findViewById(R.id.emptyView)
    }

    private fun setupToolbar() {
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setHomeAsUpIndicator(R.drawable.ic_back)
        toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupClickListeners() {
        btnStartDate.setOnClickListener { showDatePicker(isStartDate = true) }
        btnEndDate.setOnClickListener { showDatePicker(isStartDate = false) }
        btnFilter.setOnClickListener { filterExpenses() }
    }

    private fun setupRecyclerView() {
        expenseAdapter = ExpenseFilterAdapter(expensesList) { expenseWithCategory ->
            // Handle item click - show photo if exists
            if (!expenseWithCategory.expense.photoPath.isNullOrEmpty()) {
                viewPhoto(expenseWithCategory.expense.photoPath)
            } else {
                Toast.makeText(this, "No photo for this expense", Toast.LENGTH_SHORT).show()
            }
        }
        rvExpenses.layoutManager = LinearLayoutManager(this)
        rvExpenses.adapter = expenseAdapter
    }

    private fun showDatePicker(isStartDate: Boolean) {
        DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                val date = String.format("%d-%02d-%02d", year, month + 1, dayOfMonth)
                val displayDate = String.format("%02d/%02d/%d", dayOfMonth, month + 1, year)

                if (isStartDate) {
                    selectedStartDate = date
                    tvStartDate.text = "Start: $displayDate"
                    tvStartDate.setTextColor(getColor(R.color.accent_green))
                } else {
                    selectedEndDate = date
                    tvEndDate.text = "End: $displayDate"
                    tvEndDate.setTextColor(getColor(R.color.accent_green))
                }
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun filterExpenses() {
        // Validation
        when {
            selectedStartDate.isEmpty() -> {
                Toast.makeText(this, "Please select start date", Toast.LENGTH_SHORT).show()
                return
            }
            selectedEndDate.isEmpty() -> {
                Toast.makeText(this, "Please select end date", Toast.LENGTH_SHORT).show()
                return
            }
            selectedStartDate > selectedEndDate -> {
                Toast.makeText(this, "Start date must be before end date", Toast.LENGTH_LONG).show()
                return
            }
        }

        // Show loading
        btnFilter.isEnabled = false
        btnFilter.text = "Loading..."

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val expenses = database.expenseDao()
                    .getExpensesBetweenDatesWithCategory(selectedStartDate, selectedEndDate)

                withContext(Dispatchers.Main) {
                    expensesList.clear()
                    expensesList.addAll(expenses)
                    expenseAdapter.updateExpenses(expensesList)

                    // Update summary
                    val totalAmount = expenses.sumOf { it.expense.amount }
                    tvResultsSummary.text = "Found ${expenses.size} expenses • Total: ${currencyFormat.format(totalAmount)}"

                    // Show/hide empty view
                    if (expenses.isEmpty()) {
                        rvExpenses.visibility = View.GONE
                        emptyView.visibility = View.VISIBLE
                    } else {
                        rvExpenses.visibility = View.VISIBLE
                        emptyView.visibility = View.GONE
                    }

                    btnFilter.isEnabled = true
                    btnFilter.text = "SEARCH EXPENSES"

                    Toast.makeText(
                        this@ViewExpensesActivity,
                        "Found ${expenses.size} expenses",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        this@ViewExpensesActivity,
                        "Error: ${e.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                    btnFilter.isEnabled = true
                    btnFilter.text = "SEARCH EXPENSES"
                }
            }
        }
    }

    private fun viewPhoto(photoPath: String?) {
        if (photoPath.isNullOrEmpty()) {
            Toast.makeText(this, "No photo available", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            // Check if PhotoViewActivity exists, otherwise use generic intent
            val intent = Intent().apply {
                action = Intent.ACTION_VIEW
                setDataAndType(Uri.parse(photoPath), "image/*")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "Cannot open photo: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }
}
