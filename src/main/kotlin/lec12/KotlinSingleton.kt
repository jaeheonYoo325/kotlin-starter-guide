package lec12

fun main() {
    println(Singleton.a)
    Singleton.a += 10
    println(Singleton.a)
}

class KotlinSingleton {
}

// 싱글톤 패턴
object Singleton {
    var a: Int = 0
}