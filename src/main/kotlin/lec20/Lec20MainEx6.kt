package lec20

/**
 * 언제 어떤 scope function을 사용해야 할까?! - also
 * also 특징 : 객체 그 자체가 반환된다.
 * 객체를 수정하는 로직이 call chain 중간에 필요할 때
 */
fun main() {
    mutableListOf("one", "two", "three")
        .also { println("four 추가 이전 지금 값 : $it") }
        .add("four")

    val numbers = mutableListOf("one", "two", "three")
    println("The list elements before adding new one : $numbers")
    numbers.add("four")
}