package com.example.espenseapp.ui

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.espenseapp.R
import com.example.espenseapp.data.MemoryDataManager
import com.example.espenseapp.entity.Expense
import java.time.LocalDate

class AddExpenseActivity : AppCompatActivity() {

    private var expenseId: Int = -1
    private var isEditMode = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_transaction)

        expenseId = intent.getIntExtra("EXPENSE_ID", -1)
        isEditMode = expenseId != -1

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
    }

    private fun populateFields(expense: Expense) {
        findViewById<EditText>(R.id.inputAmount).setText(expense.Amount.toString())
        findViewById<EditText>(R.id.inputDescription).setText(expense.Title)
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

        val categoryId = 1

        val expense = Expense().apply {
            ExpenseId = if(isEditMode) expenseId else 0
            Title = descriptionInput
            Amount = amount
            Category = categoryId
            Date = if (isEditMode) MemoryDataManager.getExpenseById(expenseId)!!.Date else LocalDate.now()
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