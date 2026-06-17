package com.example.smartbudgetsa.activities

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.smartbudgetsa.R
import com.example.smartbudgetsa.data.AppDatabase
import com.example.smartbudgetsa.data.Category
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ManageCategoriesActivity : AppCompatActivity() {

    private lateinit var toolbar: MaterialToolbar
    private lateinit var etCategoryName: TextInputEditText
    private lateinit var btnAddCategory: MaterialButton
    private lateinit var rvCategories: RecyclerView

    private lateinit var tvCategoryCount: TextView
    private lateinit var tvCategoryBadge: TextView
    private lateinit var emptyView: android.view.View

    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_manage_categories)

        database = AppDatabase.getInstance(this)

        initializeViews()
        setupToolbar()
        setupRecyclerView()

        loadCategories()

        btnAddCategory.setOnClickListener {
            addCategory()
        }
    }

    private fun initializeViews() {

        toolbar = findViewById(R.id.toolbar)

        etCategoryName = findViewById(R.id.etCategoryName)
        btnAddCategory = findViewById(R.id.btnAddCategory)

        rvCategories = findViewById(R.id.rvCategories)

        tvCategoryCount = findViewById(R.id.tvCategoryCount)
        tvCategoryBadge = findViewById(R.id.tvCategoryBadge)

        emptyView = findViewById(R.id.emptyView)
    }

    private fun setupToolbar() {

        setSupportActionBar(toolbar)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupRecyclerView() {

        rvCategories.layoutManager =
            LinearLayoutManager(this)

        // adapter will go here later
    }

    private fun addCategory() {

        val categoryName =
            etCategoryName.text.toString().trim()

        if (categoryName.isEmpty()) {

            etCategoryName.error =
                "Enter category name"

            return
        }

        lifecycleScope.launch(Dispatchers.IO) {

            database.categoryDao().insertCategory(
                Category(
                    categoryName = categoryName
                )
            )

            withContext(Dispatchers.Main) {

                etCategoryName.setText("")

                Toast.makeText(
                    this@ManageCategoriesActivity,
                    "Category Added",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun loadCategories() {

        lifecycleScope.launch {

            database.categoryDao()
                .getAllCategories()
                .collect { categories ->

                    updateCategoryStatistics(categories)

                    if (categories.isEmpty()) {

                        emptyView.visibility =
                            android.view.View.VISIBLE

                        rvCategories.visibility =
                            android.view.View.GONE
                    }
                    else {

                        emptyView.visibility =
                            android.view.View.GONE

                        rvCategories.visibility =
                            android.view.View.VISIBLE
                    }

                    // adapter.submitList(categories)
                }
        }
    }

    private fun updateCategoryStatistics(
        categories: List<Category>
    ) {

        val categories = database.categorDao().getAllCategories()
         
        tvCategoryCount.text =
            "${categories.size} Categories"

        tvCategoryBadge.text =
            when {

                categories.size >= 10 ->
                    "🏆 Category Master"

                categories.size >= 5 ->
                    "🥈 Organizer"

                else ->
                    "No Badge Yet"
            }
    }
}