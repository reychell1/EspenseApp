package com.example.espenseapp.controller

import com.example.espenseapp.entity.Expense
import com.example.espenseapp.data.MemoryDataManager

class ExpenseController {

    private val dataManager = MemoryDataManager

    fun addExpense(expense: Expense) {
        dataManager.createExpense(expense)
    }

    fun getExpenses(): List<Expense> {
        return dataManager.getAllExpenses()
    }
}