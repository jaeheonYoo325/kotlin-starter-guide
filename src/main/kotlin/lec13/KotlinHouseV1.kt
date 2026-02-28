package lec13

fun main() {

}

/**
 * 권장되는 클래스 안의 클래스
 */
class KotlinHouseV1(
    val address: String,
    val livingRoom: LivingRoom
) {
    class LivingRoom(
        private val area: Double
    )
}