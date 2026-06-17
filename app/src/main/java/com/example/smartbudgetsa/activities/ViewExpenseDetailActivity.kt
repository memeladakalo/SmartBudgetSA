package com.example.smartbudgetsa.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.smartbudgetsa.R
import com.example.smartbudgetsa.data.AppDatabase
import com.example.smartbudgetsa.data.ExpenseWithCategory
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.google.android.material.textview.MaterialTextView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.NumberFormat
import java.util.*

/**
 * ViewExpenseDetailActivity - Shows detailed view of an expense
 * Includes full photo viewing capability
 */
class ViewExpenseDetailActivity : AppCompatActivity() {

    // UI Components
    private lateinit var toolbar: MaterialToolbar
    private lateinit var cardPhoto: MaterialCardView
    private lateinit var ivExpensePhoto: ImageView
    private lateinit var btnViewFullPhoto: MaterialButton
    private lateinit var tvCategory: MaterialTextView
    private lateinit var tvAmount: MaterialTextView
    private lateinit var tvDescription: MaterialTextView
    private lateinit var tvDateTime: MaterialTextView

    private var expenseWithCategory: ExpenseWithCategory? = null
    private val currencyFormat = NumberFormat.getCurrencyInstance(Locale.US)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_expense_detail)

        // Get expense data from intent
        expenseWithCategory = intent.getSerializableExtra("expense") as? ExpenseWithCategory

        if (expenseWithCategory == null) {
            Toast.makeText(this, "Error loading expense details", Toast.LENGTH_SHORT)
        }
    }
}
