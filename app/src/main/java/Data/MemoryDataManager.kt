package com.example.expenseease.data

import Entity.Category
import Entity.Expense


object MemoryDataManager : IDataManager {

    private val expenses = mutableListOf<Expense>()
    private val categories = mutableListOf<Category>()
    private var nextExpenseId = 1
    private var nextCategoryId = 1

    override fun createExpense(expense: Expense) {
        expense.ExpenseId = nextExpenseId++
        expenses.add(expense)
    }

    override fun getAllExpenses(): List<Expense> {
        return expenses
    }

    override fun updateExpense(expense: Expense) {
        val index = expenses.indexOfFirst { it.ExpenseId == expense.ExpenseId }
        if (index != -1) {
            expenses[index] = expense
        }
    }

    override fun deleteExpense(expense: Expense) {
        expenses.removeIf { it.ExpenseId== expense.ExpenseId }
    }

    override fun createCategory(category: Category) {
        category.CategoryId= nextCategoryId++
        categories.add(category)
    }

    override fun getAllCategories(): List<Category> {
        return categories
    }
}