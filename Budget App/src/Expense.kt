class Expense(
    amount: Double,
    date: LocalDate,
    description: String,
    category: String,
    private var methodOfPayment: String,
    private var location: String
) : Transaction(amount, date, description, category) {

    fun getMethodOfPayment() = methodOfPayment
    fun setMethodOfPayment(method: String) { methodOfPayment = method }

    fun getLocation() = location
    fun setLocation(location: String) { this.location = location }

    override fun display() {
        println("Expense: ${getAmount()} | ${getCategory()} | $methodOfPayment | $location | ${getDate()}")
    }
}