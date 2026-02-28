package lec19

/**
 * data Class는 ComponentN이란 함수도 자동으로 만들어준다.
 */
data class Person(
    val name: String,
    val age: Int
)

class Person1(
    val name: String,
    val age: Int
) {
    operator fun component1(): String {
        return this.name
    }

    operator fun component2(): Int {
        return this.age
    }
}

/**
 * 구조분해
 * 복합적인 값을 분해하여 여러 변수를 한 번에 초기화하는 것
 */
fun main() {
    val person = Person("김아무개", 100)
    val (name, age) = person

    println("이름 : ${name}, 나이 : ${age}")

    val componentName = person.component1()
    val componentAge = person.component2()

    println("이름 : ${componentName}, 나이 : ${componentAge}")

    val person1 = Person1("임아무개", 50)
    val (name1, age1) = person1

    println("이름 : ${name1}, 나이 : ${age1}")

}