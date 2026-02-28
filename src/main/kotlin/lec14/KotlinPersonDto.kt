package lec14

import lec12.KotlinPerson

fun main() {
    val dto1 = KotlinPersonDto("이미지", 100)
    val dto2 = KotlinPersonDto("이미지", 100)
    println(dto1)
    println(dto1 == dto2)
}

data class KotlinPersonDto (
    val name: String,
    val age: Int,
)

