package Entity

class Budget {

    private var budgetId: Int=0
    private var categoryId: Int=0
    private var monthlyLimit: Double=0.0
    private var currentSpent: Double=0.0
    private var month: Int=0

    constructor()

    constructor(budgetId: Int, categoryId: Int, monthlyLimit: Double, currentSpent: Double, month: Int)

    {
        this.budgetId=budgetId
        this.categoryId=categoryId
        this.monthlyLimit=monthlyLimit
        this.currentSpent=currentSpent
        this.month=month
    }

    var BudgetID: Int
        get() = this.budgetId
        set(value) {this.budgetId=value}

    var CategoryId: Int
        get() = this.categoryId
        set(value) {this.categoryId=value}

    var MonthlyLimit
        get() = this.monthlyLimit
        set(value) {this.monthlyLimit=value}

    var CurrentSpent
        get() = this.currentSpent
        set(value) {this.currentSpent=value}


    var Month
        get() = this.month
        set(value) {this.month=value}

}