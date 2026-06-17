package com.example.smartbudgetsa.activities

import android.Manifest
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.example.smartbudgetsa.data.AppDatabase
import com.example.smartbudgetsa.data.Category
import com.example.smartbudgetsa.data.Expense
import com.example.smartbudgetsa.utils.ImageUtils
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textview.MaterialTextView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.InputStream
import java.util.*

/**
 * AddExpenseActivity - Allows users to add a new expense
 */
class AddExpenseActivity : AppCompatActivity() {

    // UI Components
    private lateinit var toolbar: MaterialToolbar
    private lateinit var btnSelectDate: MaterialButton
    private lateinit var tvSelectedDate: MaterialTextView
    private lateinit var btnSelectStartTime: MaterialButton
    private lateinit var btnSelectEndTime: MaterialButton
    private lateinit var tvStartTime: MaterialTextView
    private lateinit var tvEndTime: MaterialTextView
    private lateinit var spinnerCategory: android.widget.Spinner
    private lateinit var etDescription: TextInputEditText
    private lateinit var etAmount: TextInputEditText
    private lateinit var btnSaveExpense: MaterialButton

    // Photo UI Components
    private lateinit var ivPhotoPreview: ImageView
    private lateinit var btnUploadPhoto: MaterialButton
    private lateinit var btnRemovePhoto: MaterialButton

    // Database
    private lateinit var database: AppDatabase

    // Data variables
    private var selectedDate: String = ""
    private var selectedStartTime: String = ""
    private var selectedEndTime: String = ""
    private var categoriesList = listOf<Category>()

    // Photo variables
    private var selectedPhotoUri: Uri? = null
    private var savedPhotoPath: String? = null

    // Calendar instance
    private val calendar = Calendar.getInstance()

    // Permission request code
    private val PERMISSION_REQUEST_CODE = 100

    // Photo picker launcher
    private val photoPickerLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            savedPhotoPath = ImageUtils.savePhotoToInternalStorage(this, uri)?.toString()
            selectedPhotoUri = if (savedPhotoPath != null) Uri.parse(savedPhotoPath) else uri

            if (selectedPhotoUri != null) {
                loadImageToImageView(selectedPhotoUri!!, ivPhotoPreview)
                btnRemovePhoto.visibility = View.VISIBLE
                Toast.makeText(this, "Photo added successfully!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun loadImageToImageView(uri: Uri, imageView: ImageView) {
        try {
            val inputStream: InputStream? = contentResolver.openInputStream(uri)
            val bitmap = BitmapFactory.decodeStream(inputStream)
            inputStream?.close()

            if (bitmap != null) {
                val scaledBitmap = Bitmap.createScaledBitmap(bitmap, 800, 600, true)
                imageView.setImageBitmap(scaledBitmap)
                if (bitmap != scaledBitmap) {
                    bitmap.recycle()
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
            imageView.setImageResource(R.drawable.ic_photo)
            Toast.makeText(this, "Failed to load image", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_expense)

        database = AppDatabase.getInstance(this)
        initializeViews()
        initializePhotoViews()
        setupToolbar()
        setupClickListeners()
        loadCategories()
    }

    private fun initializeViews() {
        toolbar = findViewById(R.id.toolbar)
        btnSelectDate = findViewById(R.id.btnSelectDate)
        tvSelectedDate = findViewById(R.id.tvSelectedDate)
        btnSelectStartTime = findViewById(R.id.btnSelectStartTime)
        btnSelectEndTime = findViewById(R.id.btnSelectEndTime)
        tvStartTime = findViewById(R.id.tvStartTime)
        tvEndTime = findViewById(R.id.tvEndTime)
        spinnerCategory = findViewById(R.id.spinnerCategory)
        etDescription = findViewById(R.id.etDescription)
        etAmount = findViewById(R.id.etAmount)
        btnSaveExpense = findViewById(R.id.btnSaveExpense)
    }

    private fun initializePhotoViews() {
        ivPhotoPreview = findViewById(R.id.ivPhotoPreview)
        btnUploadPhoto = findViewById(R.id.btnUploadPhoto)
        btnRemovePhoto = findViewById(R.id.btnRemovePhoto)
        ivPhotoPreview.setImageResource(R.drawable.ic_photo)
    }

    private fun setupToolbar() {
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setHomeAsUpIndicator(R.drawable.ic_back)
        toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupClickListeners() {
        btnSelectDate.setOnClickListener { showDatePicker() }
        btnSelectStartTime.setOnClickListener { showTimePicker(true) }
        btnSelectEndTime.setOnClickListener { showTimePicker(false) }
        btnSaveExpense.setOnClickListener { saveExpense() }
        btnUploadPhoto.setOnClickListener { checkPermissionAndPickPhoto() }
        btnRemovePhoto.setOnClickListener {
            selectedPhotoUri = null
            savedPhotoPath = null
            ivPhotoPreview.setImageResource(R.drawable.ic_photo)
            btnRemovePhoto.visibility = View.GONE
            Toast.makeText(this, "Photo removed", Toast.LENGTH_SHORT).show()
        }
    }

    private fun checkPermissionAndPickPhoto() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
            photoPickerLauncher.launch("image/*")
        } else {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE), PERMISSION_REQUEST_CODE)
        }
    }

    private fun showDatePicker() {
        DatePickerDialog(this, { _, year, month, day ->
            selectedDate = String.format("%04d-%02d-%02d", year, month + 1, day)
            tvSelectedDate.text = "Date: $day/${month + 1}/$year"
            tvSelectedDate.setTextColor(ContextCompat.getColor(this, R.color.secondary_green))
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show()
    }

    private fun showTimePicker(isStartTime: Boolean) {
        TimePickerDialog(this, { _, hour, minute ->
            val time = String.format("%02d:%02d", hour, minute)
            if (isStartTime) {
                selectedStartTime = time
                tvStartTime.text = "Start: $time"
                tvStartTime.setTextColor(ContextCompat.getColor(this, R.color.secondary_green))
            } else {
                selectedEndTime = time
                tvEndTime.text = "End: $time"
                tvEndTime.setTextColor(ContextCompat.getColor(this, R.color.secondary_green))
            }
        }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show()
    }

    private fun loadCategories() {
        lifecycleScope.launch(Dispatchers.IO) {
            database.categoryDao().getAllCategories().collect { categories ->
                categoriesList = categories
                withContext(Dispatchers.Main) {
                    val categoryNames = categories.map { it.categoryName }
                    val adapter = ArrayAdapter(this@AddExpenseActivity, android.R.layout.simple_spinner_dropdown_item, categoryNames)
                    spinnerCategory.adapter = adapter
                }
            }
        }
    }

    private fun saveExpense() {
        val description = etDescription.text.toString().trim()
        val amount = etAmount.text.toString().toDoubleOrNull()
        val selectedPosition = spinnerCategory.selectedItemPosition
        val selectedCategory = if (selectedPosition in categoriesList.indices) categoriesList[selectedPosition] else null

        if (selectedDate.isEmpty() || selectedStartTime.isEmpty() || selectedEndTime.isEmpty() || selectedCategory == null || description.isEmpty() || amount == null || amount <= 0) {
            Toast.makeText(this, "Please fill in all fields correctly", Toast.LENGTH_SHORT).show()
            return
        }

        btnSaveExpense.isEnabled = false
        btnSaveExpense.text = "Saving..."

        val expense = Expense(
            date = selectedDate,
            startTime = selectedStartTime,
            endTime = selectedEndTime,
            description = description,
            amount = amount,
            categoryId = selectedCategory.categoryId,
            photoPath = savedPhotoPath,
            note = null,
            createdAt = System.currentTimeMillis()
        )

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val budgetGoal = database.budgetGoalDao().getBudgetGoal()
                if (budgetGoal != null) {
                    val currentMonthTotal = database.expenseDao().getTotalSpendingBetweenDates(selectedDate.substring(0, 7) + "-01", selectedDate.substring(0, 7) + "-31") ?: 0.0
                    if (currentMonthTotal + amount > budgetGoal.maximumAmount) {
                        withContext(Dispatchers.Main) {
                            Toast.makeText(this@AddExpenseActivity, "⚠ Warning: This expense exceeds your monthly budget goal!", Toast.LENGTH_LONG).show()
                        }
                    }
                }

                val expenseId = database.expenseDao().insertExpense(expense)
                val count = database.expenseDao().getExpenseCount()

                withContext(Dispatchers.Main) {
                    if (expenseId > 0) {
                        Toast.makeText(this@AddExpenseActivity, "Expense saved successfully!", Toast.LENGTH_SHORT).show()
                        if (count >= 20) {
                            Toast.makeText(this@AddExpenseActivity, "🏆 Consistent Saver Badge Earned!", Toast.LENGTH_LONG).show()
                        }
                        finish()
                    } else {
                        Toast.makeText(this@AddExpenseActivity, "Failed to save expense", Toast.LENGTH_SHORT).show()
                        btnSaveExpense.isEnabled = true
                        btnSaveExpense.text = "SAVE EXPENSE"
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@AddExpenseActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                    btnSaveExpense.isEnabled = true
                    btnSaveExpense.text = "SAVE EXPENSE"
                }
            }
        }
    }
}
