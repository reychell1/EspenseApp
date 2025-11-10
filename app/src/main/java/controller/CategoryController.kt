package com.example.expenseease.controller

import Entity.Category
import com.example.expenseease.data.MemoryDataManager

class CategoryController {

    private val dataManager = MemoryDataManager

    fun addCategory(category: Category) {
        dataManager.createCategory(category)
    }

    fun getCategories(): List<Category> {
        return dataManager.getAllCategories()
    }
}