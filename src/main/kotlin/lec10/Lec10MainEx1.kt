package lec10

fun main() {
    Derive(300)
}

open class Base(
    open val number: Int = 100
) {

    init {
        println("Base Class")
        println(number)
    }
}

class Derive(
    override val number: Int
) : Base(number) {

    init {
        println("Derive Class")
    }
}