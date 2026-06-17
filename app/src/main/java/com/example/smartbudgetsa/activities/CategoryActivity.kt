package com.example.smartbudgetsa.activities

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.smartbudgetsa.adapters.CategoryAdapter
import com.example.smartbudgetsa.data.AppDatabase
import com.example.smartbudgetsa.data.Category
import com.example.smartbudgetsa.activities.databinding.ActivityCategoryBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * CategoryActivity - Allows users to create and manage expense categories
 * Features:
 * - Add new categories
 * - View list of existing categories
 * - Delete categories
 */
class CategoryActivity : AppCompatActivity() {

    // ViewBinding instance
    private lateinit var binding: ActivityCategoryBinding
    
    // Database
    private lateinit var database: AppDatabase

    // Adapter for RecyclerView
    private lateinit var categoryAdapter: CategoryAdapter

    // List to hold categories
    private var categoriesList = mutableListOf<Category>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize ViewBinding
        binding = ActivityCategoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize database
        database = AppDatabase.getInstance(this)

        // Set up toolbar
        setupToolbar()

        // Set up RecyclerView
        setupRecyclerView()

        // Start observing categories Flow from database
        observeCategories()

        // Set up add button click listener
        binding.btnAddCategory.setOnClickListener {
            addCategory()
        }
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setHomeAsUpIndicator(R.drawable.ic_back)

        binding.toolbar.setNavigationOnClickListener {
            finish()  // Go back to previous screen
        }
    }

    private fun setupRecyclerView() {
        categoryAdapter = CategoryAdapter(categoriesList) { category ->
            // This lambda is called when delete button is clicked
            deleteCategory(category)
        }
        binding.rvCategories.layoutManager = LinearLayoutManager(this)
        binding.rvCategories.adapter = categoryAdapter
    }

    private fun observeCategories() {
        // Collect Flow from Room - this updates automatically when data changes
        lifecycleScope.launch {
            database.categoryDao().getAllCategories().collect { categories ->
                categoriesList.clear()
                categoriesList.addAll(categories)
                
                // Update adapter
                categoryAdapter.updateCategories(categories)
                
                // Update UI based on categories count
                binding.tvCategoryCount.text = String.format(java.util.Locale.getDefault(), "%d Categories", categories.size)
                binding.emptyView.visibility = if (categories.isEmpty()) View.VISIBLE else View.GONE
                
                // Update badge based on progress
                updateBadge(categories.size)
            }
        }
    }

    private fun updateBadge(count: Int) {
        binding.tvCategoryBadge.text = when {
            count >= 10 -> "🏆 Category Master"
            count >= 5 -> "🥈 Category Explorer"
            else -> "No Badge Yet"
        }
    }

    private fun addCategory() {
        val categoryName = binding.etCategoryName.text.toString().trim()

        // Validation
        if (categoryName.isEmpty()) {
            binding.etCategoryName.error = "Please enter a category name"
            return
        }

        // Disable button to prevent multiple clicks
        binding.btnAddCategory.isEnabled = false

        // Save to database using coroutine
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                // Check if category already exists
                val existingCategory = database.categoryDao().getCategoryByName(categoryName)

                if (existingCategory != null) {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(this@CategoryActivity, "Category already exists!", Toast.LENGTH_SHORT).show()
                        binding.btnAddCategory.isEnabled = true
                    }
                    return@launch
                }

                // Create new category
                val newCategory = Category(
                    categoryName = categoryName,
                    createdAt = System.currentTimeMillis()
                )

                // Insert into database
                database.categoryDao().insertCategory(newCategory)

                withContext(Dispatchers.Main) {
                    Toast.makeText(this@CategoryActivity, "Category added!", Toast.LENGTH_SHORT).show()
                    binding.etCategoryName.text?.clear()
                    binding.btnAddCategory.isEnabled = true
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@CategoryActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                    binding.btnAddCategory.isEnabled = true
                }
            }
        }
    }

    private fun deleteCategory(category: Category) {
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                // Delete category
                database.categoryDao().deleteCategory(category)

                withContext(Dispatchers.Main) {
                    Toast.makeText(this@CategoryActivity, "Category deleted", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@CategoryActivity, "Error deleting: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
