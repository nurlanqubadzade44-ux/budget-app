class Budget {

    private val incomeList = mutableListOf<Income>()
    private val expenseList = mutableListOf<Expense>()

    fun addIncome(income: Income) {
        incomeList.add(income)
        println("Income added.")
    }

    fun addExpense(expense: Expense) {
        expenseList.add(expense)
        println("Expense added.")
    }

    fun removeIncome(income: Income) {
        incomeList.remove(income)
        println("Income removed.")
    }

    fun removeExpense(expense: Expense) {
        expenseList.remove(expense)
        println("Expense removed.")
    }

    fun viewTransactions() {
        println("\n--- Income ---")
        incomeList.forEach { it.display() }

        println("\n--- Expenses ---")
        expenseList.forEach { it.display() }
    }

    fun viewBudgetSummary() {
        val totalIncome = incomeList.sumOf { it.getAmount() }
        val totalExpense = expenseList.sumOf { it.getAmount() }

        println("\n--- Budget Summary ---")
        println("Total Income: $totalIncome")
        println("Total Expense: $totalExpense")
        println("Balance: ${totalIncome - totalExpense}")
    }
}