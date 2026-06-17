package com.example.smartbudgetsa.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.smartbudgetsa.R
import com.example.smartbudgetsa.databinding.ActivityDashboardBinding
import com.example.smartbudgetsa.adapters.ExpenseAdapter
import com.example.smartbudgetsa.data.AppDatabase
import com.example.smartbudgetsa.data.Expense
import com.example.smartbudgetsa.models.ExpenseWithCategory
import com.example.smartbudgetsa.viewmodels.DashboardViewModel
import com.example.smartbudgetsa.viewmodels.DashboardViewModelFactory
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileWriter

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding
    private val viewModel: DashboardViewModel by viewModels {
        DashboardViewModelFactory(AppDatabase.getInstance(this).expenseDao())
    }
    private lateinit var expenseAdapter: ExpenseAdapter
    
    private lateinit var database: AppDatabase

    private var fullName: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        database = AppDatabse.getInstance(this)

        fullName = intent.getStringExtra("fullName") ?: "User"
        binding.tvWelcomeMessage.text = getString(R.string.welcome_message, fullName)
            
        
       
    

        setupToolbar()
        setupNavigationDrawer()
        setupRecyclerView()
        setupClickListeners()
        loadSampleData()
        updateSmartSpendIndicator()
        observeViewModel()
        checkBadges()

         lifecycleScope.launch {
            updateSmartSpendIndicator()
        }

        
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setHomeAsUpIndicator(R.drawable.ic_menu)

        binding.toolbar.setNavigationOnClickListener {
            binding.drawerLayout.open()
        }
    }

    private fun setupRecyclerView() {
        expenseAdapter = ExpenseAdapter(
            onItemClick = { expense ->
                Toast.makeText(
                    this,
                    getString(R.string.expense_toast_msg, expense.expense.description),
                    Toast.LENGTH_SHORT
                ).show()
            },
            onDeleteClick = { expense ->
                viewModel.deleteExpense(expense.expense)
                Toast.makeText(
                    this,
                    getString(R.string.expense_deleted),
                    Toast.LENGTH_SHORT
                ).show()
            }
        )

        binding.rvRecentTransactions.apply {
            layoutManager = LinearLayoutManager(this@DashboardActivity)
            adapter = expenseAdapter
        }
    }

    private fun setupNavigationDrawer() {
        binding.navView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_profile -> {
                    showComingSoonToast(R.string.profile_feature)
                    binding.drawerLayout.close()
                    true
                }
                R.id.nav_budgets -> {
                    showComingSoonToast(R.string.budgets_feature)
                    binding.drawerLayout.close()
                    true
                }
                R.id.nav_reports -> {
                    startActivity(Intent(this, CategoryTotalsActivity::class.java))
                    binding.drawerLayout.close()
                    true
                }
                R.id.nav_settings -> {
                    showComingSoonToast(R.string.settings_feature)
                    binding.drawerLayout.close()
                    true
                }
                R.id.nav_logout -> {
                    Toast.makeText(this, getString(R.string.logged_out), Toast.LENGTH_SHORT).show()
                    finish()
                    true
                }
                else -> false
            }
        }
    }

    private fun setupClickListeners() {
        binding.btnAddExpense.setOnClickListener {
            startActivity(Intent(this, AddExpenseActivity::class.java))
        }
        binding.btnAddIncome.setOnClickListener {
            showComingSoonToast(R.string.add_income_feature)
        }
        binding.btnViewReports.setOnClickListener {
            startActivity(Intent(this, CategoryTotalsActivity::class.java))
        }
        binding.btnSettings.setOnClickListener {
            showComingSoonToast(R.string.settings_feature)
        }
        binding.btnManageCategories.setOnClickListener {
            startActivity(Intent(this, CategoryActivity::class.java))
        }
        binding.btnExportData.setOnClickListener {
    exportData()
        }

    }

  private suspend fun updateSmartSpendIndicator() {

    val budgetGoal =
        database.budgetGoalDao().getBudgetGoal()

    if (budgetGoal != null) {

        val currentMonthTotal =
            database.expenseDao()
                .getTotalSpendingBetweenDates(
                    "2026-06-01",
                    "2026-06-30"
                ) ?: 0.0

        val percentageUsed =
            ((currentMonthTotal /
                    budgetGoal.maximumAmount) * 100)
                .toInt()

        runOnUiThread {

            progressSmartSpend.progress =
                percentageUsed.coerceAtMost(100)

            tvBudgetPercentage.text =
                "$percentageUsed% of budget used"

            when {

                percentageUsed <= 50 -> {
                    tvSmartSpendStatus.text =
                        "🟢 Excellent Spending"
                }

                percentageUsed <= 80 -> {
                    tvSmartSpendStatus.text =
                        "🟡 Moderate Spending"
                }

                percentageUsed <= 100 -> {
                    tvSmartSpendStatus.text =
                        "🟠 High Spending"
                }

                else -> {
                    tvSmartSpendStatus.text =
                        "🔴 Budget Exceeded"
                }
            }
        }
    }
}

    private fun observeViewModel() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
               viewModel.recentExpenses.collect { expenses ->
                expenseAdapter.submitList(expenses)

                 updateSmartSpendIndicator()
}
                }
            }
        }
    }

    private fun checkBadges() {
        lifecycleScope.launch {
            val expenseCount = viewModel.getExpenseCount()
            val badge = when {
                expenseCount >= 30 -> getString(R.string.badge_gold)
                expenseCount >= 20 -> getString(R.string.badge_silver)
                expenseCount >= 5 -> getString(R.string.badge_bronze)
                else -> getString(R.string.badge_none)
            }
            binding.tvBadge.text = badge
        }
    }

    private fun loadSampleData() {
        binding.tvTotalBalance.text = getString(R.string.sample_balance)
        binding.tvSmartSpend.text = getString(R.string.sample_smart_spend)
    }

    private fun showComingSoonToast(featureResId: Int) {
        Toast.makeText(
            this,
            getString(R.string.feature_coming_soon, getString(featureResId)),
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun exportData() {

    lifecycleScope.launch {

        try {

            val expenses =
                viewModel.recentExpenses.value

            val file = File(
                getExternalFilesDir(null),
                "SmartBudgetExport.csv"
            )

            val writer = FileWriter(file)

            writer.append(
                "Description,Amount,Category\n"
            )

            expenses.forEach {

                writer.append(
                    "${it.expense.description},"
                )

                writer.append(
                    "${it.expense.amount},"
                )

                writer.append(
                    "${it.categoryName}\n"
                )
            }

            writer.flush()
            writer.close()

            Toast.makeText(
                this@DashboardActivity,
                "Data exported successfully",
                Toast.LENGTH_LONG
            ).show()

        } catch (e: Exception) {

            Toast.makeText(
                this@DashboardActivity,
                "Export failed: ${e.message}",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}



