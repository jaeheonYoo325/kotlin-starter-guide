package lec08

/**
 * 3. named argument
 */
fun main() {
    // builder를 직접 만들지 않고 builder의 장점을 가지게 된다.
    printNameAndGender(gender ="FEMAIL", name = "김아무개")
}

fun printNameAndGender(name: String, gender: String) {
    println(name)
    println(gender)
}