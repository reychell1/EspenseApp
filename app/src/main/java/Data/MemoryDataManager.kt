package com.example.espenseapp.data

import com.example.espenseapp.entity.Category
import com.example.espenseapp.entity.Expense
import java.time.LocalDate

object MemoryDataManager : IDataManager {

    private val expenses = mutableListOf<Expense>()
    private val categories = mutableListOf<Category>()
    private var nextExpenseId = 1
    private var nextCategoryId = 1

    init {
        val foodCategory = Category(nextCategoryId++, "Food expenses")
        val transportCategory = Category(nextCategoryId++, "Transport")
        val receiptsCategory = Category(nextCategoryId++, "Receipts")
        val traveltCategory = Category(nextCategoryId++, "Travel")
        val groserieCategory = Category(nextCategoryId++, "Groceries")
        val housingCategory = Category(nextCategoryId++, "Others")
        categories.addAll(listOf(foodCategory, traveltCategory, transportCategory, receiptsCategory, housingCategory, groserieCategory))

        expenses.add(Expense(nextExpenseId++, "Dinner at Café", 24.50, foodCategory.CategoryId, LocalDate.of(2025, 9, 21), "Dinner with colleagues", ""))
        expenses.add(Expense(nextExpenseId++, "Buss", 50.00, transportCategory.CategoryId, LocalDate.of(2025, 9, 20), "Monthly public transport pass", ""))
        expenses.add(Expense(nextExpenseId++, "House Recepits", 750.00, receiptsCategory.CategoryId, LocalDate.of(2025, 9, 19), "Logo design for a client", ""))
        expenses.add(Expense(nextExpenseId++, "Groceries", 85.30, foodCategory.CategoryId, LocalDate.of(2025, 9, 18), "Weekly grocery shopping", ""))
        expenses.add(Expense(nextExpenseId++, "Rent", 1200.00, housingCategory.CategoryId, LocalDate.of(2025, 9, 1), "Monthly rent payment", ""))
    }

    override fun createExpense(expense: Expense) {
        expense.ExpenseId = nextExpenseId++
        expenses.add(expense)
    }

    override fun getAllExpenses(): List<Expense> {
        return expenses.sortedByDescending { it.Date }
    }

    fun getExpenseById(id: Int): Expense? {
        return expenses.find { it.ExpenseId == id }
    }

    override fun updateExpense(expense: Expense) {
        val index = expenses.indexOfFirst { it.ExpenseId == expense.ExpenseId }
        if (index != -1) {
            expenses[index] = expense
        }
    }

    override fun deleteExpense(expense: Expense) {
        expenses.removeIf { it.ExpenseId == expense.ExpenseId }
    }

    fun deleteExpenseById(id: Int) {
        expenses.removeIf { it.ExpenseId == id }
    }

    override fun createCategory(category: Category) {
        category.CategoryId = nextCategoryId++
        categories.add(category)
    }

    override fun getAllCategories(): List<Category> {
        return categories
    }

    fun getCategoryById(id: Int): Category? {
        return categories.find { it.CategoryId == id }
    }
}