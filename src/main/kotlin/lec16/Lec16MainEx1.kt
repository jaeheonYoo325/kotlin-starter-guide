package lec16

fun JavaPerson.nextYearAge(): Int {
    println("확장 함수")
    return this.age + 1
}

fun main() {
    val person = JavaPerson("A", "B", 100)

    // 코틀린의 확장 함수보다 자바의 멤버 함수를 우선적으로 호출
    person.nextYearAge()
}