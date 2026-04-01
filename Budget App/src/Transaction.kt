import java.time.LocalDate

abstract class Transaction(
    private var amount: Double,
    private var date: LocalDate,
    private var description: String,
    private var category: String
) : Categorizable {

    fun getAmount() = amount
    fun setAmount(amount: Double) { this.amount = amount }

    fun getDate() = date
    fun setDate(date: LocalDate) { this.date = date }

    fun getDescription() = description
    fun setDescription(description: String) { this.description = description }

    override fun getCategory() = category
    override fun setCategory(category: String) { this.category = category }

    abstract fun display()
}