package com.example.espenseapp.ui

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.espenseapp.R
import com.example.espenseapp.data.MemoryDataManager
import com.example.espenseapp.entity.Expense
import java.time.format.DateTimeFormatter

class ExpenseDetailActivity : AppCompatActivity() {

    private var expenseId: Int = -1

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

        val expense = MemoryDataManager.getExpenseById(expenseId)
        if (expense == null) {
            handleErrorAndFinish("Transaction could not be loaded")
            return
        }

        populateView(expense)
        setupButtons(expense)
    }

    private fun populateView(expense: Expense) {
        val category = MemoryDataManager.getCategoryById(expense.Category)
        val formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy • hh:mm a")

        findViewById<TextView>(R.id.tvDetailCategory).text = category?.Name ?: "Unknown"
        findViewById<TextView>(R.id.tvDetailDescription).text = expense.Title
        findViewById<TextView>(R.id.tvDetailDate).text = expense.Date.atStartOfDay().format(formatter)
    }

    private fun setupButtons(expense: Expense) {
        findViewById<Button>(R.id.btnEdit).setOnClickListener {
            val intent = Intent(this, AddExpenseActivity::class.java).apply {
                putExtra("EXPENSE_ID", expense.ExpenseId)
            }
            startActivity(intent)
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