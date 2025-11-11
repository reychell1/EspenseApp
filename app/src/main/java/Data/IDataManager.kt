package com.example.expenseease.data

import Entity.Category
import Entity.Expense


interface IDataManager {

    fun createExpense(expense: Expense)
    fun getAllExpenses(): List<Expense>
    fun updateExpense(expense: Expense)
    fun deleteExpense(expense: Expense)

    fun createCategory(category: Category)
    fun getAllCategories(): List<Category>
}