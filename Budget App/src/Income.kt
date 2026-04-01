class Income(
    amount: Double,
    date: LocalDate,
    description: String,
    category: String,
    private var sourceOfIncome: String
) : Transaction(amount, date, description, category) {

    fun getSourceOfIncome() = sourceOfIncome
    fun setSourceOfIncome(source: String) { sourceOfIncome = source }

    override fun display() {
        println("Income: ${getAmount()} | ${getCategory()} | Source: $sourceOfIncome | ${getDate()}")
    }
}