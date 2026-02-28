package lec03

fun main() {
    val person = Person("김아무개", 100)
    val log = "사람의 이름은 ${person.name}이고 나이는 ${person.age}세 입니다."
    println(log)

    println("=======================")

    val name = "최아무개"
    println("이름 : $name")

    println("=======================")

    val strIpt = """
        ABC
        EFG
        ${name}
    """.trimIndent()
    println(strIpt)

    println("=======================")

    val strIdx = "ABCDE"
    val ch = strIdx[1]
    println(ch)

}