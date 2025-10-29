
fun main() {

    val encoded = encode("aaaabccaadeeee".toList())
    val decoded = decode(listOf(Pair(4, 'a'), Pair(1, 'b'), Pair(2, 'c'), Pair(2, 'a'), Pair(1, 'd'), Pair(4, 'e')))

    println(lastElement(listOf(1, 1, 2, 3, 5, 8))) // Saída: 8
    println(secondLastElement(listOf(1, 1, 2, 3, 5, 8))) // Saída: 5
    println(isPalindrome(listOf(1, 2, 3, 2, 1))) // Saída: true
    println(isPalindrome(listOf(1, 2, 3, 4))) // Saída: false
    println(encoded) // Saída: [(4, a), (1, b), (2, c), (2, a), (1, d), (4, e)]
    println(decoded) // Saída: [a, a, a, a, b, c, c, a, a, d, e, e, e, e]
    println(7.isPrime())  // Saída: true
    println(10.isPrime()) // Saída: false
    println(gcd(36, 63)) // Saída: 9
    println(listPrimesInRange(7..31)) // Saída: [7, 11, 13, 17, 19, 23, 29, 31]
}
fun <T> lastElement(list: List<T>): T = list.last()

fun <T> secondLastElement(list: List<T>): T {
    require(list.size >= 2) { "A lista deve ter pelo menos dois elementos para ter um penúltimo." }
    return list[list.size - 2]
}
fun <T> isPalindrome(list: List<T>): Boolean {
    return list == list.reversed()
}
fun <T> encode(list: List<T>): List<Pair<Int, T>> {
    if (list.isEmpty()) return emptyList()

    val result = mutableListOf<Pair<Int, T>>()
    var count = 0
    var currentElement = list.first()

    for (element in list) {
        if (element == currentElement) {
            count++
        } else {
            result.add(Pair(count, currentElement))
            currentElement = element
            count = 1
        }
    }

    result.add(Pair(count, currentElement))
    return result
}

fun <T> decode(encodedList: List<Pair<Int, T>>): List<T> {
    return encodedList.flatMap { (count, element) ->
        // Cria uma lista com 'element' repetido 'count' vezes
        List(count) { element }
    }
}

fun Int.isPrime(): Boolean {
    if (this <= 1) return false
    if (this <= 3) return true
    if (this % 2 == 0 || this % 3 == 0) return false

    var i = 5
    while (i * i <= this) {
        if (this % i == 0 || this % (i + 2) == 0) return false
        i += 6
    }
    return true
}

fun gcd(a: Int, b: Int): Int {
    require(a >= 0 && b >= 0) { "Os números devem ser não-negativos." }

    var numA = a
    var numB = b

    while (numB != 0) {
        val temp = numB
        numB = numA % numB
        numA = temp
    }
    return numA
}

fun listPrimesInRange(range: IntRange): List<Int> {
    // Filtra o intervalo para incluir apenas os números que são primos
    return range.filter { it.isPrime() }
}