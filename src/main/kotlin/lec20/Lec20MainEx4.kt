package lec20

data class Person3(
    val name: String,
    val age: Int,
    val hobby: String
)

/**
 * 언제 어떤 scope function을 사용해야 할까?! - run
 * 객체 조기화와 반환 값의 계산을 동시에 해야할 때
 */
fun main() {
    /* 객체를 만들어 DB에 바로 저장하고, 그 인스턴스를 활용할 때
    val person = Person3("김아무개", 100).run(personRepository::save)

    val person = Person3("김아무개", 100).run {
        hobby = "독서"
        personRepository.save(this)
    }
     */
}