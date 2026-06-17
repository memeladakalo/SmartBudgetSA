package com.example.smartbudgetsa.adapters

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.smartbudgetsa.R
import com.example.smartbudgetsa.data.ExpenseWithCategory
import java.text.NumberFormat
import java.util.*

/**
 * Adapter for displaying filtered expenses in RecyclerView
 */
class ExpenseFilterAdapter(
    private var expenses: List<ExpenseWithCategory>,
    private val onItemClick: (ExpenseWithCategory) -> Unit
) : RecyclerView.Adapter<ExpenseFilterAdapter.ExpenseViewHolder>() {

    private val currencyFormat = NumberFormat.getCurrencyInstance(Locale.US)

    class ExpenseViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvCategoryName: TextView = itemView.findViewById(R.id.tvCategoryName)
        val tvAmount: TextView = itemView.findViewById(R.id.tvAmount)
        val tvDescription: TextView = itemView.findViewById(R.id.tvDescription)
        val tvDateTime: TextView = itemView.findViewById(R.id.tvDateTime)
        val ivPhotoIndicator: ImageView = itemView.findViewById(R.id.ivPhotoIndicator)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExpenseViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_filtered_expense, parent, false)
        return ExpenseViewHolder(view)
    }

    override fun onBindViewHolder(holder: ExpenseViewHolder, position: Int) {
        val expenseWithCategory = expenses[position]
        val expense = expenseWithCategory.expense

        // Set data
        holder.tvCategoryName.text = expenseWithCategory.categoryName
        holder.tvAmount.text = currencyFormat.format(expense.amount)
        holder.tvDescription.text = expense.description
        holder.tvDateTime.text = "${expense.date} • ${expense.startTime} - ${expense.endTime}"

        // Show photo indicator if photo exists
        if (!expense.photoPath.isNullOrEmpty()) {
            holder.ivPhotoIndicator.visibility = View.VISIBLE
        } else {
            holder.ivPhotoIndicator.visibility = View.GONE
        }

        // Set click listener
        holder.itemView.setOnClickListener {
            onItemClick(expenseWithCategory)
        }
    }

    override fun getItemCount(): Int = expenses.size

    fun updateExpenses(newExpenses: List<ExpenseWithCategory>) {
        expenses = newExpenses
        notifyDataSetChanged()
    }
}