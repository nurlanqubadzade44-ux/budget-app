class TransactionList {
    private val transactionList = mutableListOf<Transaction>()

    fun addTransaction(transaction: Transaction) {
        transactionList.add(transaction)
        println("Transaction added.")
    }

    fun removeTransaction(transaction: Transaction) {
        transactionList.remove(transaction)
        println("Transaction removed.")
    }

    fun viewTransactions() {
        println("\n--- All Transactions ---")
        transactionList.forEach { it.display() }  // Polymorphism
    }
}