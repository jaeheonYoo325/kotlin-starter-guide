package lec20

/**
 * 언제 어떤 scope function을 사용해야 할까?! - let
 */
fun main() {
    // 하나 이상의 함수를 call chain 결과로 호출할 때
    val strings1 = listOf("APPLE", "CAR")
    strings1.map { it.length }
        .filter { it > 3 }
        .let(::println)

    // 위와 동일한 코드
    val strings2 = listOf("APPLE", "CAR")
    strings2.map { it.length }
        .filter { it > 3 }
        .let { length -> println(length) }

    // non-null 값에 대해서만 code block을 실행시킬 때
    val str = "Hello"
    val length = str?.let {
        println(it.uppercase())
        it.length
    }

    // 일회성으로 제한된 영역에 지역 변수를 만들 때
    val numbers = listOf("one", "two", "three", "four")
    val modifiedFirstItem = numbers.first()
        .let { firstItem ->
            if (firstItem.length >= 5) firstItem else "!$firstItem!"
        }.uppercase()
    println(modifiedFirstItem)
}