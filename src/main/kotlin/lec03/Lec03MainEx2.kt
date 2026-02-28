package lec03

fun main() {
    printAgeIfPerson3(null)
    printAgeIfPerson3(Person("", 100))
}

fun printAgeIfPerson1(obj: Any) {
    if (obj is Person) {
        val person = obj as Person
        println(person.age)
    }
}

fun printAgeIfPerson2(obj: Any) {
    if (obj !is Person) {
        val person = obj as Person
        println(person.age)
    }
}

fun printAgeIfPerson3(obj: Any?) {
    val person = obj as? Person
    println(person?.age)
}