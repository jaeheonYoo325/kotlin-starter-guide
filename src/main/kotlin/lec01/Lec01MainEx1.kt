package lec01

fun main() {

    var number1 = 10L // (1)
    // number1 = 5L // 재할당 가능

    val number2 = 10L // (2)
    // number2 = 5L // 컴파일 오류 발생

    var number3: Long? = 1_000L // (3)
    number3 = null

    var person = Person("최태현") // (4)
}