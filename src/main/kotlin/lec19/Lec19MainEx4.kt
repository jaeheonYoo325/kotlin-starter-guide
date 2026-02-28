package lec19
/**
 * Jump와 Label
 * 특정 expression에 라벨이름@ 을 붙여 하나의 라벨로 간주하고
 * break, continue, return 등을 사용하는 기능
 *
 * 라벨을 사용한 Jump는 사용하지 않는 것을 강력 추천
 */
fun main() {
    val numbers = listOf(1, 2, 3)
    numbers.map { number -> number + 1 }
        .forEach{ number -> println(number)}

    for (number in numbers) {
        if (number == 2) {
            break
        }
    }

    // forEach문에서는 break, continue, return 사용하지 못하기 떄문에
    // 아래와 같이 사용 가능하다

    // break
    run {
        numbers.forEach { number ->
            if (number == 2) {
                return@run
            }
        }
    }

    // continue
    numbers.forEach { number ->
        if (number == 2) {
            return@forEach
        }
    }
}