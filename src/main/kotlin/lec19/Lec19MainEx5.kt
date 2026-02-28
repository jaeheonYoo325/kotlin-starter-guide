package lec19

/**
 * Jump와 Label
 * 특정 expression에 라벨이름@ 을 붙여 하나의 라벨로 간주하고
 * break, continue, return 등을 사용하는 기능
 *
 * 라벨을 사용한 Jump는 사용하지 않는 것을 강력 추천
 */
fun main() {

    loop@for (i in 1..100) {
        for (j in 1..100) {
            if (j == 2) {
                break@loop
            }
            println("${i} ${j}")
        }
    }

}