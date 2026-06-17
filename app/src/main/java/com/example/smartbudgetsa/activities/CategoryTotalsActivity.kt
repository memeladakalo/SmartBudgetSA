package com.example.smartbudgetsa.activities

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.smartbudgetsa.adapters.CategoryTotalAdapter
import com.example.smartbudgetsa.data.AppDatabase
import com.example.smartbudgetsa.models.CategoryTotal
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.components.LimitLine
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.*

/**
 * CategoryTotalsActivity - Shows spending breakdown by category
 */
class CategoryTotalsActivity : AppCompatActivity() {

    private var startDate = ""
    private var endDate = ""

    // UI Components
    private lateinit var toolbar: MaterialToolbar
    private lateinit var rvCategoryTotals: RecyclerView
    private lateinit var btnStartDate: MaterialButton
    private lateinit var btnEndDate: MaterialButton
    private lateinit var btnAnalyze: MaterialButton
    private lateinit var tvStartDate: TextView
    private lateinit var tvEndDate: TextView
    private lateinit var tvTotalSpending: TextView
    private lateinit var barChart: BarChart

    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category_totals)

        database = AppDatabase.getInstance(this)

        toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        rvCategoryTotals = findViewById(R.id.rvCategoryTotals)
        btnStartDate = findViewById(R.id.btnStartDate)
        btnEndDate = findViewById(R.id.btnEndDate)
        btnAnalyze = findViewById(R.id.btnAnalyze)
        tvStartDate = findViewById(R.id.tvStartDate)
        tvEndDate = findViewById(R.id.tvEndDate)
        tvTotalSpending = findViewById(R.id.tvTotalSpending)
        barChart = findViewById(R.id.barChart)

        rvCategoryTotals.layoutManager = LinearLayoutManager(this)

        btnAnalyze.setOnClickListener {
            loadCategoryTotals()
        }

        btnStartDate.setOnClickListener {
            showStartDatePicker()
        }

        btnEndDate.setOnClickListener {
            showEndDatePicker()
        }
    }

    private fun showCategoryGraph(
        categoryTotals: List<CategoryTotal>,
        minGoal: Double,
        maxGoal: Double
    ) {
        val entries = ArrayList<BarEntry>()
        val labels = ArrayList<String>()

        categoryTotals.forEachIndexed { index, item ->
            entries.add(BarEntry(index.toFloat(), item.totalAmount.toFloat()))
            labels.add(item.categoryName)
        }

        val dataSet = BarDataSet(entries, "Spending By Category")
        val data = BarData(dataSet)

        barChart.data = data
        barChart.xAxis.valueFormatter = IndexAxisValueFormatter(labels)
        barChart.xAxis.granularity = 1f
        barChart.xAxis.labelRotationAngle = -45f
        
        val leftAxis = barChart.axisLeft
        leftAxis.removeAllLimitLines()

        if (minGoal > 0) {
            val minLine = LimitLine(minGoal.toFloat(), "Minimum Goal")
            leftAxis.addLimitLine(minLine)
        }

        if (maxGoal > 0) {
            val maxLine = LimitLine(maxGoal.toFloat(), "Maximum Goal")
            leftAxis.addLimitLine(maxLine)
        }

        barChart.visibility = View.VISIBLE
        barChart.invalidate()
    }

    private fun loadCategoryTotals() {
        if (startDate.isEmpty() || endDate.isEmpty()) {
            Toast.makeText(this, "Please select start and end dates", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val categoryTotals = database.expenseDao().getCategoryTotalsBetweenDates(startDate, endDate)
                val budgetGoal = database.budgetGoalDao().getBudgetGoal()

                withContext(Dispatchers.Main) {
                    val totalSpent = categoryTotals.sumOf { it.totalAmount }
                    tvTotalSpending.text = String.format("R %.2f", totalSpent)

                    if (budgetGoal != null) {
                        showCategoryGraph(categoryTotals, budgetGoal.minimumAmount, budgetGoal.maximumAmount)
                    } else {
                        showCategoryGraph(categoryTotals, 0.0, 0.0)
                    }

                    rvCategoryTotals.adapter = CategoryTotalAdapter(categoryTotals, totalSpent)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@CategoryTotalsActivity, e.message ?: "An error occurred", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    private fun showStartDatePicker() {
        val calendar = Calendar.getInstance()
        DatePickerDialog(
            this,
            { _, year, month, day ->
                startDate = String.format("%04d-%02d-%02d", year, month + 1, day)
                tvStartDate.text = startDate
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun showEndDatePicker() {
        val calendar = Calendar.getInstance()
        DatePickerDialog(
            this,
            { _, year, month, day ->
                endDate = String.format("%04d-%02d-%02d", year, month + 1, day)
                tvEndDate.text = endDate
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }
}
