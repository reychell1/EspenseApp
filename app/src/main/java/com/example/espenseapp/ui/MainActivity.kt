package com.example.espenseapp.ui

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.espenseapp.R
import com.example.espenseapp.data.MemoryDataManager

class MainActivity : AppCompatActivity() {

    private lateinit var transactionAdapter: TransactionAdapter
    private lateinit var transactionsListView: ListView
    private lateinit var searchEditText: EditText

    private val activityLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        if (it.resultCode == Activity.RESULT_OK) {
            refreshTransactionList()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnAddTransaction: Button = findViewById(R.id.btnAddTransaction)
        transactionsListView = findViewById(R.id.listTransactions)
        searchEditText = findViewById(R.id.etSearch)

        setupListView()
        setupSearch()

        btnAddTransaction.setOnClickListener {
            val intent = Intent(this, AddExpenseActivity::class.java)
            activityLauncher.launch(intent)
        }
    }

    private fun setupListView() {
        val expenses = MemoryDataManager.getAllExpenses()
        transactionAdapter = TransactionAdapter(this, expenses)
        transactionsListView.adapter = transactionAdapter

        transactionsListView.setOnItemClickListener { _, _, position, _ ->
            val selectedExpense = transactionAdapter.getItem(position)
            val intent = Intent(this, ExpenseDetailActivity::class.java).apply {
                putExtra("EXPENSE_ID", selectedExpense?.ExpenseId)
            }
            activityLauncher.launch(intent)
        }
    }

    private fun setupSearch() {
        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                transactionAdapter.filter.filter(s)
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun refreshTransactionList() {
        val expenses = MemoryDataManager.getAllExpenses()
        transactionAdapter.updateData(expenses)
        searchEditText.text.clear()
    }
}