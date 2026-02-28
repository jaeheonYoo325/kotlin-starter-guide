package lec09

fun main() {
    val person = Person("김아무개", 100)
    println(person.name)

    // Setter
    person.age = 10

    // Getter
    println(person.age)

    println("======================")

    val person2 = Person("최아무개")
    println(person2.name)
    println(person2.age)

    println("======================")

    val person3 = Person()
    println(person3.name)
    println(person3.age)

    println("======================")

    Person()
}