fun calculateFactorial(number: Int): Long {
    var result = 1L
    for (i in 1..number) {
        result *= i
    }
    return result
}

fun main() {
    print("Digite um número: ")
    val input = readLine()!!.toInt()

    val factorial = calculateFactorial(input)
    println("Fatorial de $input = ${calculateFactorial(input)}")
}
