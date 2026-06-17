package com.example.smartbudgetsa.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.smartbudgetsa.R
import com.example.smartbudgetsa.data.Expense
import com.example.smartbudgetsa.models.ExpenseWithCategory
import java.text.NumberFormat
import java.util.Locale

/**
 * ExpenseAdapter - Displays expenses in a RecyclerView using ListAdapter for better performance
 */
class ExpenseAdapter(
    private val onItemClick: (ExpenseWithCategory) -> Unit,
    private val onDeleteClick: (ExpenseWithCategory) -> Unit
) : ListAdapter<ExpenseWithCategory, ExpenseAdapter.ExpenseViewHolder>(ExpenseDiffCallback()) {

    class ExpenseViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvCategoryName: TextView = itemView.findViewById(R.id.tvCategoryName)
        val tvDescription: TextView = itemView.findViewById(R.id.tvDescription)
        val tvAmount: TextView = itemView.findViewById(R.id.tvAmount)
        val tvDateTime: TextView = itemView.findViewById(R.id.tvDateTime)
        val btnDeleteExpense: TextView = itemView.findViewById(R.id.btnDeleteExpense)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExpenseViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_expense, parent, false)
        return ExpenseViewHolder(view)
    }

    override fun onBindViewHolder(holder: ExpenseViewHolder, position: Int) {
        val expenseWithCategory = getItem(position)
        val expense = expenseWithCategory.expense
        val categoryName = expenseWithCategory.categoryName

        val currencyFormat = NumberFormat.getCurrencyInstance(Locale.US)
        val formattedAmount = currencyFormat.format(expense.amount)

        val dateTimeDisplay = "${expense.date} • ${expense.startTime} - ${expense.endTime}"

        holder.tvCategoryName.text = categoryName
        holder.tvDescription.text = expense.description
        holder.tvAmount.text = formattedAmount
        holder.tvDateTime.text = dateTimeDisplay

        if (expense.amount > 100) {
            holder.tvAmount.setTextColor(holder.itemView.context.getColor(R.color.warning_orange))
        } else {
            holder.tvAmount.setTextColor(holder.itemView.context.getColor(R.color.accent_green))
        }

        holder.itemView.setOnClickListener {
            onItemClick(expenseWithCategory)
        }

        holder.btnDeleteExpense.setOnClickListener {
            onDeleteClick(expenseWithCategory)
        }
    }

    private class ExpenseDiffCallback : DiffUtil.ItemCallback<ExpenseWithCategory>() {
        override fun areItemsTheSame(oldItem: ExpenseWithCategory, newItem: ExpenseWithCategory): Boolean {
            return oldItem.expense.expenseId == newItem.expense.expenseId
        }

        override fun areContentsTheSame(oldItem: ExpenseWithCategory, newItem: ExpenseWithCategory): Boolean {
            return oldItem == newItem
        }
    }
}