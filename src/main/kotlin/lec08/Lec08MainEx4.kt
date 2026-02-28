package lec08

/**
 * 4.같은타입의여러파라미터받기(가변인자)
 */
fun main() {
    printAll("A", "B", "C")
    println("=====================")

    val array = arrayOf("A", "B", "C")
    printAll(*array)
}

fun printAll(vararg strings: String) {
    for (str in strings) {
        println(str)
    }
}