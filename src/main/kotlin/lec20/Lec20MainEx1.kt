package lec20

data class Person(
    val name: String,
    val age: Int
)

fun main() {

}

/**
 * scope funtion : 일시적인 영역을 형상하는 함수
 * 람다를 사용해 일시적인 영역을 만들고
 * 코드를 간결하게 만들거나, method chaning에 활용하는 함수를
 * scope function이라고 한다.
 */
fun printPerson(person: Person?) {
    // Safe Call(.?) 을 사용
    // person이 null이 아닐 때 let을 호출
    person?.let {
        println(it.name)
        println(it.age)
    }
    /*
    if (person != null) {
        println(person.name)
        println(person.age)
    }
    */
}