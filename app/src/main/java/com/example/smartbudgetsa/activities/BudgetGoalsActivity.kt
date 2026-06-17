package com.example.smartbudgetsa.activities

import android.os.Bundle
import android.widget.SeekBar
import android.widget.Toast
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.smartbudgetsa.data.AppDatabase
import com.example.smartbudgetsa.data.BudgetGoal
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textview.MaterialTextView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.*

/**
 * BudgetGoalsActivity - Allows users to set monthly budget goals
 */
class BudgetGoalsActivity : AppCompatActivity() {

    // UI Components
    private lateinit var toolbar: MaterialToolbar
    private lateinit var etMinimumAmount: TextInputEditText
    private lateinit var etMaximumAmount: TextInputEditText
    private lateinit var seekBarMaxAmount: SeekBar
    private lateinit var tvSeekBarValue: MaterialTextView
    private lateinit var btnSaveGoals: MaterialButton
    private lateinit var progressBudget: ProgressBar
    private lateinit var tvCurrentSpending: TextView
    private lateinit var tvBudgetFeedback: TextView
    private lateinit var tvGoalAnalysis: TextView
    private lateinit var tvBadge: TextView

    // Database
    private lateinit var database: AppDatabase

    // Currency formatter (South Africa Rand)
    private val currencyFormat = NumberFormat.getCurrencyInstance(Locale("en", "ZA"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_budget_goals)
        
        database = AppDatabase.getInstance(this)

        initializeViews()
        setupToolbar()
        setupSeekBar()
        loadGoals()
        loadMonthlyProgress()
        checkBadges()
        setupSaveButton()
    }

    private fun initializeViews() {
        toolbar = findViewById(R.id.toolbar)
        etMinimumAmount = findViewById(R.id.etMinimumGoal)
        etMaximumAmount = findViewById(R.id.etMaximumGoal)
        seekBarMaxAmount = findViewById(R.id.seekBarMaxGoal)
        tvSeekBarValue = findViewById(R.id.tvSeekBarValue)
        btnSaveGoals = findViewById(R.id.btnSaveGoals)
        progressBudget = findViewById(R.id.progressBudget)
        tvCurrentSpending = findViewById(R.id.tvCurrentSpending)
        tvBudgetFeedback = findViewById(R.id.tvBudgetFeedback)
        tvBadge = findViewById(R.id.tvBadge)
        tvGoalAnalysis = findViewById(R.id.tvGoalAnalysis)
    }

    private fun setupToolbar() {
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setHomeAsUpIndicator(R.drawable.ic_back)
        toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupSeekBar() {
        seekBarMaxAmount.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                val value = progress.toDouble()
                etMaximumAmount.setText(value.toString())
                tvSeekBarValue.text = currencyFormat.format(value)
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
    }

    private fun loadGoals() {
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val budgetGoal = database.budgetGoalDao().getBudgetGoal()
                withContext(Dispatchers.Main) {
                    if (budgetGoal != null) {
                        etMinimumAmount.setText(budgetGoal.minimumAmount.toString())
                        etMaximumAmount.setText(budgetGoal.maximumAmount.toString())
                        seekBarMaxAmount.progress = budgetGoal.maximumAmount.toInt()
                        tvSeekBarValue.text = currencyFormat.format(budgetGoal.maximumAmount)
                    } else {
                        etMinimumAmount.setText("0")
                        etMaximumAmount.setText("1000")
                        seekBarMaxAmount.progress = 1000
                        tvSeekBarValue.text = currencyFormat.format(1000.0)
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@BudgetGoalsActivity, "Error loading goals: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun loadMonthlyProgress() {
        lifecycleScope.launch(Dispatchers.IO) {
            val calendar = Calendar.getInstance()
            calendar.set(Calendar.DAY_OF_MONTH, 1)
            val startDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(calendar.time)

            calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH))
            val endDate = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(calendar.time)

            val totalSpent = database.expenseDao().getTotalSpendingBetweenDates(startDate, endDate) ?: 0.0
            val goal = database.budgetGoalDao().getBudgetGoal()

            withContext(Dispatchers.Main) {
                updateBudgetProgress(totalSpent, goal?.minimumAmount ?: 0.0, goal?.maximumAmount ?: 1000.0)
            }
        }
    }

    private fun updateBudgetProgress(totalSpent: Double, minGoal: Double, maxGoal: Double) {
        tvCurrentSpending.text = String.format(Locale.getDefault(), "Current Spending: R %.2f", totalSpent)
        
        val percentage = if (maxGoal > 0) ((totalSpent / maxGoal) * 100).toInt() else 0
        progressBudget.progress = percentage.coerceAtMost(100)

        when {
            totalSpent < minGoal -> {
                tvBudgetFeedback.text = "Below minimum spending goal"
                tvGoalAnalysis.text = "You are below your minimum budget goal."
            }
            totalSpent > maxGoal -> {
                tvBudgetFeedback.text = "Above maximum spending goal"
                tvGoalAnalysis.text = "You exceeded your maximum budget."
            }
            else -> {
                tvBudgetFeedback.text = "Within budget range"
                tvGoalAnalysis.text = "You are within your budget goals."
                tvBadge.text = "🏆 Budget Master Badge"
            }
        }
    }

    private fun checkBadges() {
        lifecycleScope.launch(Dispatchers.IO) {
            val expenseCount = database.expenseDao().getExpenseCount()
            val badgeText = when {
                expenseCount >= 20 -> "🥇 Consistent Saver Badge"
                expenseCount >= 5 -> "🥈 Budget Tracker Badge"
                else -> "No Badge Yet"
            }
            withContext(Dispatchers.Main) {
                tvBadge.text = badgeText
            }
        }
    }

    private fun setupSaveButton() {
        btnSaveGoals.setOnClickListener { saveGoals() }
    }

    private fun saveGoals() {
        val minimumText = etMinimumAmount.text.toString().trim()
        val maximumText = etMaximumAmount.text.toString().trim()

        val minimumGoal = minimumText.toDoubleOrNull()
        val maximumGoal = maximumText.toDoubleOrNull()

        // Validation
        when {
            minimumText.isEmpty() -> {
                etMinimumAmount.error = "Minimum goal is required"
                return
            }
            maximumText.isEmpty() -> {
                etMaximumAmount.error = "Maximum goal is required"
                return
            }
            minimumGoal == null || maximumGoal == null -> {
                Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show()
                return
            }
            maximumGoal <= minimumGoal -> {
                etMaximumAmount.error = "Maximum goal must be greater than minimum goal"
                return
            }
        }

        btnSaveGoals.isEnabled = false
        btnSaveGoals.text = "Saving..."

        val budgetGoal = BudgetGoal(id = 1, minimumAmount = minimumGoal, maximumAmount = maximumGoal)

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                database.budgetGoalDao().insertBudgetGoal(budgetGoal)
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@BudgetGoalsActivity, "Budget goals saved successfully!", Toast.LENGTH_LONG).show()
                    btnSaveGoals.isEnabled = true
                    btnSaveGoals.text = "SAVE GOALS"
                    loadMonthlyProgress()
                    finish()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@BudgetGoalsActivity, "Error saving goals: ${e.message}", Toast.LENGTH_SHORT).show()
                    btnSaveGoals.isEnabled = true
                    btnSaveGoals.text = "SAVE GOALS"
                }
            }
        }
    }
}
