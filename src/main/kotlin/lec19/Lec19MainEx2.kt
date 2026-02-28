package lec19

import lec19.a.printHelloWorld as printHelloWorldA
import lec19.b.printHelloWorld as printHelloWorldB

/**
 * as import
 * 다른 패키지의 같은 이름 함수를 동시에 가져올 때 유용
 */
fun main() {
    printHelloWorldA()
    printHelloWorldB()
}