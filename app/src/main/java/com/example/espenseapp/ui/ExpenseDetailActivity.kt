package com.example.espenseapp.ui

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.espenseapp.R
import com.example.espenseapp.data.MemoryDataManager
import com.example.espenseapp.entity.Expense
import java.text.NumberFormat
import java.time.format.DateTimeFormatter
import java.util.Locale

class ExpenseDetailActivity : AppCompatActivity() {

    private var expenseId: Int = -1
    private lateinit var expense: Expense

    private val editLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            setResult(Activity.RESULT_OK) // Notify MainActivity to refresh
            reloadExpenseData()
        }
    }

    private val deleteLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        if (it.resultCode == Activity.RESULT_OK) {
            setResult(Activity.RESULT_OK)
            finish()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_transaction_detail)

        expenseId = intent.getIntExtra("EXPENSE_ID", -1)
        if (expenseId == -1) {
            handleErrorAndFinish("Transaction not found")
            return
        }

        val loadedExpense = MemoryDataManager.getExpenseById(expenseId)
        if (loadedExpense == null) {
            handleErrorAndFinish("Transaction could not be loaded")
            return
        }
        expense = loadedExpense

        populateView(expense)
        setupButtons()
    }

    private fun reloadExpenseData() {
        val reloadedExpense = MemoryDataManager.getExpenseById(expenseId)
        if (reloadedExpense == null) {
            handleErrorAndFinish("Transaction could not be reloaded")
            return
        }
        expense = reloadedExpense
        populateView(expense)
    }

    private fun populateView(expense: Expense) {
        val category = MemoryDataManager.getCategoryById(expense.Category)
        val formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy • hh:mm a")
        val currencyFormat = NumberFormat.getCurrencyInstance(Locale.US)

        findViewById<TextView>(R.id.tvDetailAmount).text = currencyFormat.format(expense.Amount)
        findViewById<TextView>(R.id.tvDetailCategory).text = category?.Name ?: "Unknown"
        findViewById<TextView>(R.id.tvDetailDescription).text = expense.Title
        findViewById<TextView>(R.id.tvDetailDate).text = expense.Date.atStartOfDay().format(formatter)

        val receiptImageView = findViewById<ImageView>(R.id.imgReceipt)
        if (expense.Receipt.isNotBlank()) {
            receiptImageView.visibility = View.VISIBLE
            Glide.with(this)
                .load(Uri.parse(expense.Receipt))
                .into(receiptImageView)
        } else {
            receiptImageView.visibility = View.GONE
        }
    }

    private fun setupButtons() {
        findViewById<Button>(R.id.btnEdit).setOnClickListener {
            val intent = Intent(this, AddExpenseActivity::class.java).apply {
                putExtra("EXPENSE_ID", expense.ExpenseId)
            }
            editLauncher.launch(intent)
        }

        findViewById<Button>(R.id.btnDelete).setOnClickListener {
            val intent = Intent(this, DeleteExpenseActivity::class.java).apply {
                putExtra("EXPENSE_ID", expense.ExpenseId)
            }
            deleteLauncher.launch(intent)
        }

        findViewById<TextView>(R.id.btnClose).setOnClickListener {
            finish()
        }
    }

    private fun handleErrorAndFinish(message: String) {
        Toast.makeText(this, "Error: $message", Toast.LENGTH_SHORT).show()
        finish()
    }
}