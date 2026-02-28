package lec20

import lec19.Person

data class Person2(
    val name: String,
    val age: Int
)

/**
 * scope function의 분류
 *
 * 람다의 결과 : let , run
 * 객체 그 자체 : also, apply
 * with
 *
 * it 사용 : let, also
 * this 사용 : run, apply
 *
 * it : 생략이 불가능한 대신, 다른 이름을 붙일 수 있다
 * this : 생략이 가능한 대신, 다른 이름을 붙일 수 없다
 */
fun main() {
    val person = Person("김아무개", 100)

    val value1 = person.let {
        it.age
    }

    val value2 = person.run {
        this.age
    }

    val value3 = person.also {
        it.age
    }

    val value4 = person.apply {
        this.age
    }
}