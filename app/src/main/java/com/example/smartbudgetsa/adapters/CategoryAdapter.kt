package com.example.smartbudgetsa.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.smartbudgetsa.data.Category
import com.example.smartbudgetsa.R
import com.google.android.material.button.MaterialButton

/**
 * Adapter for displaying categories in a RecyclerView
 * Handles displaying each category and delete button clicks
 */
class CategoryAdapter(
    private var categories: List<Category>,
    private val onDeleteClick: (Category) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    /**
     * ViewHolder class - holds references to views for each item
     */
    class CategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvCategoryIcon: TextView = itemView.findViewById(R.id.tvCategoryIcon)
        val tvCategoryName: TextView = itemView.findViewById(R.id.tvCategoryName)
        val btnDeleteCategory: MaterialButton = itemView.findViewById(R.id.btnDeleteCategory)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category, parent, false)
        return CategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categories[position]

        // Display category name
        holder.tvCategoryName.text = category.categoryName

        // Simple emoji detection - shows first character or default icon
        val firstChar = category.categoryName.firstOrNull()
        holder.tvCategoryIcon.text = if (firstChar?.isLetter() == true) "$firstChar" else "📁"

        // Set delete button click listener
        holder.btnDeleteCategory.setOnClickListener {
            onDeleteClick(category)
        }
    }

    override fun getItemCount(): Int = categories.size

    /**
     * Update the adapter with new data
     */
    fun updateCategories(newCategories: List<Category>) {
        categories = newCategories
        notifyDataSetChanged()  // Refresh the entire list
    }
}