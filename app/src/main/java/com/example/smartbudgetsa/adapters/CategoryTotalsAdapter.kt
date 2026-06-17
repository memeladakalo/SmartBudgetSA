package com.example.smartbudgetsa.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.smartbudgetsa.R
import com.example.smartbudgetsa.data.CategoryTotal
import java.text.NumberFormat
import java.util.Locale

class CategoryTotalAdapter(
    private var categoryTotals: List<CategoryTotal>,
    private var maxTotal: Double
) : RecyclerView.Adapter<CategoryTotalAdapter.CategoryTotalViewHolder>() {

    private val currencyFormat = NumberFormat.getCurrencyInstance(Locale("en", "ZA"))

    class CategoryTotalViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvCategoryName: TextView = itemView.findViewById(R.id.tvCategoryName)
        val tvTotalAmount: TextView = itemView.findViewById(R.id.tvTotalAmount)
        val tvPercentage: TextView = itemView.findViewById(R.id.tvPercentage)
        val progressBar: ProgressBar = itemView.findViewById(R.id.progressBar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryTotalViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category_totals, parent, false)
        return CategoryTotalViewHolder(view)
    }

    override fun onBindViewHolder(holder: CategoryTotalViewHolder, position: Int) {
        val categoryTotal = categoryTotals[position]

        holder.tvCategoryName.text = categoryTotal.categoryName
        holder.tvTotalAmount.text = currencyFormat.format(categoryTotal.totalAmount)

        val percentage = if (maxTotal > 0) {
            ((categoryTotal.totalAmount / maxTotal) * 100).toInt()
        } else {
            0
        }

        holder.tvPercentage.text = "$percentage% of total spending"
        holder.progressBar.max = 100
        holder.progressBar.progress = percentage
    }

    override fun getItemCount(): Int = categoryTotals.size

    fun updateCategoryTotals(newTotals: List<CategoryTotal>, newMaxTotal: Double) {
        categoryTotals = newTotals
        maxTotal = newMaxTotal
        notifyDataSetChanged()
    }
}