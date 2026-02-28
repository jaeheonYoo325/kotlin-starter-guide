package lec13

fun main() {

}

/**
 * 권장되지 않는 클래스 안의 클래스
 */
class KotlinHouseV2(
    val address: String,
    val livingRoom: LivingRoom
) {
    inner class LivingRoom(
        private val area: Double
    ) {
        val address: String
            get() = this@KotlinHouseV2.address
    }
}