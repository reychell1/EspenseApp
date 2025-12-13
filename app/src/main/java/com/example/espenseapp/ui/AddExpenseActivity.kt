package com.example.espenseapp.ui

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.example.espenseapp.R
import com.example.espenseapp.data.MemoryDataManager
import com.example.espenseapp.entity.Category
import com.example.espenseapp.entity.Expense
import java.io.File
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.util.Date
import java.util.Locale

class AddExpenseActivity : AppCompatActivity() {

    private var expenseId: Int = -1
    private var isEditMode = false
    private lateinit var categorySpinner: Spinner
    private lateinit var categories: List<Category>
    private lateinit var receiptImageView: ImageView
    private var receiptUri: Uri? = null
    private var tempImageUri: Uri? = null

    private lateinit var takePictureLauncher: ActivityResultLauncher<Uri>
    private lateinit var selectImageLauncher: ActivityResultLauncher<String>
    private lateinit var requestCameraPermissionLauncher: ActivityResultLauncher<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_transaction)

        expenseId = intent.getIntExtra("EXPENSE_ID", -1)
        isEditMode = expenseId != -1

        categorySpinner = findViewById(R.id.inputCategory)
        receiptImageView = findViewById(R.id.ivReceiptPreview)

        setupCategorySpinner()
        setupLaunchers()

        val titleTextView = findViewById<TextView>(R.id.add_transaction_title)

        if (isEditMode) {
            titleTextView.text = getString(R.string.edit_transaction)
            val expense = MemoryDataManager.getExpenseById(expenseId)
            if (expense != null) {
                populateFields(expense)
            }
        } else {
            titleTextView.text = getString(R.string.add_transaction)
        }

        findViewById<Button>(R.id.btnSaveTransaction).setOnClickListener {
            if (isEditMode) {
                showUpdateConfirmationDialog()
            } else {
                saveTransaction()
            }
        }

        findViewById<TextView>(R.id.btnClose).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnUploadPhoto).setOnClickListener {
            showImagePickDialog()
        }
    }

    private fun setupCategorySpinner() {
        categories = MemoryDataManager.getAllCategories()
        val categoryNames = categories.map { it.Name }
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categoryNames)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        categorySpinner.adapter = adapter
    }

    private fun setupLaunchers() {
        takePictureLauncher = registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success) {
                receiptUri = tempImageUri
                receiptImageView.setImageURI(receiptUri)
                receiptImageView.visibility = View.VISIBLE
            }
        }

        selectImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                receiptUri = it
                receiptImageView.setImageURI(receiptUri)
                receiptImageView.visibility = View.VISIBLE
            }
        }

        requestCameraPermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
            if (isGranted) {
                tempImageUri = createTempImageUri()
                takePictureLauncher.launch(tempImageUri)
            } else {
                Toast.makeText(this, "Camera permission is required to take photos", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun populateFields(expense: Expense) {
        findViewById<EditText>(R.id.inputAmount).setText(expense.Amount.toString())
        findViewById<EditText>(R.id.inputDescription).setText(expense.Title)
        val categoryPosition = categories.indexOfFirst { it.CategoryId == expense.Category }
        if (categoryPosition != -1) {
            categorySpinner.setSelection(categoryPosition)
        }
        if (expense.Receipt.isNotBlank()) {
            receiptUri = Uri.parse(expense.Receipt)
            receiptImageView.setImageURI(receiptUri)
            receiptImageView.visibility = View.VISIBLE
        } else {
            receiptImageView.visibility = View.GONE
        }
    }

    private fun saveTransaction() {
        val amountInput = findViewById<EditText>(R.id.inputAmount).text.toString()
        val descriptionInput = findViewById<EditText>(R.id.inputDescription).text.toString()

        if (amountInput.isBlank() || descriptionInput.isBlank()) {
            Toast.makeText(this, getString(R.string.toast_empty_fields), Toast.LENGTH_SHORT).show()
            return
        }
        val amount = amountInput.toDoubleOrNull()
        if (amount == null) {
            Toast.makeText(this, getString(R.string.toast_invalid_amount), Toast.LENGTH_SHORT).show()
            return
        }

        val selectedCategoryPosition = categorySpinner.selectedItemPosition
        val categoryId = categories[selectedCategoryPosition].CategoryId

        val expense = Expense().apply {
            ExpenseId = if (isEditMode) expenseId else 0
            Title = descriptionInput
            Amount = amount
            Category = categoryId
            Date = if (isEditMode) MemoryDataManager.getExpenseById(expenseId)?.Date ?: LocalDate.now() else LocalDate.now()
            Receipt = receiptUri?.toString() ?: ""
        }

        if (isEditMode) {
            MemoryDataManager.updateExpense(expense)
        } else {
            MemoryDataManager.createExpense(expense)
        }

        Toast.makeText(this, getString(R.string.toast_transaction_saved), Toast.LENGTH_SHORT).show()
        setResult(Activity.RESULT_OK)
        finish()
    }

    private fun showImagePickDialog() {
        val options = arrayOf("Take Photo", "Choose from Gallery", "Cancel")
        AlertDialog.Builder(this)
            .setTitle("Choose your receipt")
            .setItems(options) { dialog, which ->
                when (which) {
                    0 -> {
                        when {
                            ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED -> {
                                tempImageUri = createTempImageUri()
                                takePictureLauncher.launch(tempImageUri)
                            }
                            else -> {
                                requestCameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                            }
                        }
                    }
                    1 -> selectImageLauncher.launch("image/*")
                    2 -> dialog.dismiss()
                }
            }
            .show()
    }

    private fun createTempImageUri(): Uri {
        val timeStamp: String = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val storageDir: File? = getExternalFilesDir(Environment.DIRECTORY_PICTURES)
        val imageFile = File.createTempFile("JPEG_${timeStamp}_", ".jpg", storageDir)
        return FileProvider.getUriForFile(this, "${applicationContext.packageName}.provider", imageFile)
    }

    private fun showUpdateConfirmationDialog() {
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.confirm_update_title))
            .setMessage(getString(R.string.confirm_update_message))
            .setPositiveButton(getString(R.string.save)) { _, _ ->
                saveTransaction()
            }
            .setNegativeButton(getString(R.string.cancel), null)
            .show()
    }
}