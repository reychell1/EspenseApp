package com.example.espenseapp.ui

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.espenseapp.R
import com.example.espenseapp.data.MemoryDataManager

class DeleteExpenseActivity : AppCompatActivity() {

    private var expenseId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_delete)

        expenseId = intent.getIntExtra("EXPENSE_ID", -1)

        val btnConfirmDelete: Button = findViewById(R.id.btnConfirmDelete)
        btnConfirmDelete.setOnClickListener {
            if (expenseId != -1) {
                MemoryDataManager.deleteExpenseById(expenseId)
                Toast.makeText(this, getString(R.string.toast_transaction_deleted), Toast.LENGTH_SHORT).show()

                setResult(Activity.RESULT_OK)
                finish()
            } else {
                Toast.makeText(this, "Error: Could not delete transaction", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        val btnCancelDelete: Button = findViewById(R.id.btnCancelDelete)
        btnCancelDelete.setOnClickListener {
            finish()
        }
    }
}