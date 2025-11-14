package com.example.espenseapp.entity

class Category {
    private var categoryId: Int = 0
    private var name: String = ""

    constructor()

    constructor(categoryId: Int, name: String) {
        this.categoryId = categoryId
        this.name = name
    }

    var CategoryId: Int
        get() = this.categoryId
        set(value) {
            this.categoryId = value
        }

    var Name: String
        get() = this.name
        set(value) {
            this.name = value
        }
}