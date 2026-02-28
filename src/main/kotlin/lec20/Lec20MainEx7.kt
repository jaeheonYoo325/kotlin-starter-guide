package lec20

data class Person5(
    val name: String,
    val age: Int
)

data class PersonDto(
    val name: String,
    val age: Int
)

/**
 * 언제 어떤 scope function을 사용해야 할까?! - with
 * 특정 객체를 다른 객체로 변환해야 하는데,
 * 모듈 간의 의존성에 의해 정적 팩토리 혹은 toClass 함수를 만들기 어려울 때
 */
fun main() {
    val person = Person5("홍길동", 20)

    val dto = with(person) {
        PersonDto(
            name = name,
            age = age,
        )
    }

    println(dto)
}