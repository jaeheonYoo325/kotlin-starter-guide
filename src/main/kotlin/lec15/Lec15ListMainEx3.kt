package lec15

fun main() {

    // 불변
    // val numbers = listOf(100, 200)

    // 가변
    val numbers = mutableListOf(100, 200)
    numbers.add(300)

    // 하나를 가져오기
    println(numbers[0])

    // For Each
    for (number in numbers) {
        println(numbers)
    }

    for ((idx, value) in numbers.withIndex()) {
        println("$idx $value")
    }
}