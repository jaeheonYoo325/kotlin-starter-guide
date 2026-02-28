package lec20

data class Person4(
    val name: String,
    val age: Int
) {
    var hobby: String = ""
}
/**
 * 언제 어떤 scope function을 사용해야 할까?! - apply
 * apply 특징 : 객체 그 자체가 반환된다.
 * 객체 설정을 할 때에 객체를 수정하는 로직이 call chain 중간에 필요할 때
 */
fun main() {

}

fun createPerson(
    name: String,
    age: Int,
    hobby: String,
): Person4 {
    return Person4(
        name = name,
        age = age,
    ).apply {
        this.hobby = hobby
    }
}