package lec08

/**
 * 1.함수 선언문법
 */
fun main() {
    val num1 = 10
    val num2 = 20

    var result = 0
    result = max(num1, num2)
    println("result = ${result}")
}

fun max(a: Int, b: Int) = if (a > b) a else b

/*
fun max(a: Int, b: Int): Int =
    if (a > b) {
        a
    } else {
        b
    }

*/

/*
fun max(a: Int, b: Int): Int {
    return if (a > b) {
        a
    } else {
        b
    }
}
*/
