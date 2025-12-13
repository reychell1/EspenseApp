package com.example.espenseapp.entity

import java.time.LocalDate

class Expense {

    private var expenseId: Int=0
    private var title: String =""
    private var amount: Double=0.0
    private var categoryId: Int=0
    private var date: LocalDate = LocalDate.now()
    private var note: String=""
    private var receipt: String=""

    constructor()

    constructor(expenseId: Int, title: String, amount: Double, categoryId: Int, date: LocalDate, note: String, receipt: String)

    {
        this.expenseId=expenseId
        this.title=title
        this.amount=amount
        this.categoryId=categoryId
        this.date=date
        this.note = note
        this.receipt = receipt
    }

    var ExpenseId: Int
        get() = this.expenseId
        set(value) {this.expenseId=value}

    var Title: String
        get() = this.title
        set(value) {this.title=value}

    var Amount: Double
        get() = this.amount
        set(value) {this.amount=value}

    var Category: Int
        get() = this.categoryId
        set(value) {this.categoryId=value}

    var Date: LocalDate
        get() = this.date
        set(value) {this.date=value}
        
    var Note: String
        get() = this.note
        set(value) {this.note=value}
        
    var Receipt: String
        get() = this.receipt
        set(value) {this.receipt=value}
}