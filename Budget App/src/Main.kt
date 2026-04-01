import java.time.LocalDate

fun main() {

    val budget = Budget()

    val income1 = Income(2000.0, LocalDate.now(), "Salary", "Job", "Company")
    val expense1 = Expense(150.0, LocalDate.now(), "Groceries", "Food", "Card", "Market")
    val expense2 = Expense(50.0, LocalDate.now(), "Transport", "Travel", "Cash", "Bus")

    budget.addIncome(income1)
    budget.addExpense(expense1)
    budget.addExpense(expense2)

    budget.viewTransactions()
    budget.viewBudgetSummary()

    // Using TransactionList
    val transactionList = TransactionList()
    transactionList.addTransaction(income1)
    transactionList.addTransaction(expense1)

    transactionList.viewTransactions()
}