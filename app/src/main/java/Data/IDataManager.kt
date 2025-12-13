package com.example.espenseapp.data

import com.example.espenseapp.entity.Category
import com.example.espenseapp.entity.Expense

interface IDataManager {
    fun createExpense(expense: Expense)
    fun getAllExpenses(): List<Expense>
    fun updateExpense(expense: Expense)
    fun deleteExpense(expense: Expense)

    fun createCategory(category: Category)
    fun getAllCategories(): List<Category>
}