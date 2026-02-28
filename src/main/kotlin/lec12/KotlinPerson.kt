package lec12

fun main() {
}

/**
 * companion object : 클래스와 동행하는 유일한 오브젝트
 * 즉 동반객체도 하나의 객체로 간주된다.
 * 때문에 이름을 붙일수도 있고, interface를 구현할 수도 있다.
 */
class KotlinPerson private constructor(
    var name: String,
    var age: Int,
) {
    companion object Factory : Log {
        private const val MIN_AGE = 1

        fun newBaby(name: String): KotlinPerson {
            return KotlinPerson(name, MIN_AGE)
        }

        override fun log() {
            println("나느 Person 클래스의 동행객체 Factory에요")
        }
    }
}