package lec08

/**
 * 2. default parameter
 */
fun main() {
    repeat("Hello World", 3, true)
    println("========================")

    repeat("Hello World", 3)
    println("========================")

    repeat("Hello World")
    println("========================")

    repeat("Hello World", useNewLine = false)
}

fun repeat(str: String, num: Int = 3, useNewLine: Boolean = true) {
    for (i in 1..num) {
        if (useNewLine) {
            println(str)
        } else {
            print(str)
        }
    }
}