package com.example.espenseapp.controller

import com.example.espenseapp.entity.Category
import com.example.espenseapp.data.MemoryDataManager

class CategoryController {

    private val dataManager = MemoryDataManager

    fun addCategory(category: Category) {
        dataManager.createCategory(category)
    }

    fun getCategories(): List<Category> {
        return dataManager.getAllCategories()
    }
}