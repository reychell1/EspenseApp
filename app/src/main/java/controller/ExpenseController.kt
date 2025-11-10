package com.example.expenseease.controller

import Entity.Expense
import com.example.expenseease.data.MemoryDataManager


class ExpenseController {

    private val dataManager = MemoryDataManager

    fun addExpense(expense: Expense) {
        dataManager.createExpense(expense)
    }

    fun getExpenses(): List<Expense> {
        return dataManager.getAllExpenses()
    }
}