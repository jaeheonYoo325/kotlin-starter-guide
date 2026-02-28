package lec19

import lec17.Fruit

fun main() {

}

/**
 * Type Alias
 * 긴 이름의 클래스 혹은 함수 타입이 있을 때
 * 축약하거나 더 좋은 이름을 쓸 때 유용
 */
typealias FruitFilter = (Fruit) -> Boolean

private fun filterFruit(fruits: List<Fruit>, filter: FruitFilter): List<Fruit> {
    return fruits.filter(filter)
}