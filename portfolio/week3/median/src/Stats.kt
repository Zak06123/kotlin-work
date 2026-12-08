// Task 7.7.1: statistics functions


fun median(numbers: List<Double>): Double {

    if (numbers.size == 0) {
        throw IllegalArgumentException("List Empty")
    }
    val sortedNum=numbers.sorted()
    if (sortedNum.size % 2 == 0) {
        val a = sortedNum.size/2
        val hb = a
        val lb = a - 1
        return (sortedNum[hb] + sortedNum[lb]) / 2
    } else {
        val b = sortedNum.size / 2
        return sortedNum[b]
    }
}