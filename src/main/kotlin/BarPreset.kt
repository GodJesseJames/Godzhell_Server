class BarPreset(val barId: Int, private val amounts: IntArray) {
    val amount: Int
        get() = amounts.first()
}