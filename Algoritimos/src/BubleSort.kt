fun bubbleSort(vector: IntArray): IntArray {
    val n = vector.size

    for (i in 0 until n - 1) {

        for (j in 0 until n - i - 1) {
            if (vector[j] > vector[j + 1]) {
                val temp = vector[j]
                vector[j] = vector[j + 1]
                vector[j + 1] = temp
            }
        }

    }
    return vector
}

fun main() {
    val numbers = intArrayOf(5, 3, 2, 4, 7, 1, 0, 6)
    val sortedNumbers = bubbleSort(numbers)
    println("Lista ordenada: ${sortedNumbers.joinToString(", ")}")
}
