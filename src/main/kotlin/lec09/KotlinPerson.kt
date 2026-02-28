package lec09

// class Person (constructor) 생략 가능
class Person (
    val name: String,
    var age: Int
) {

    val uppercaseName: String
        get() = this.name.uppercase()

    // fun getUppercaseName(): String = this.name.uppercase()

    /*
    fun getUppercaseName(): String {
        return this.name.uppercase()
    }
    */

    // 커스텀 Setter
    // Setter 자체를 지양하기 때문에 커스텀 Setter 사용X
    /* backing field
    var name = name
        set(value) {
            field = value.uppercase()
        }
    */

    init {
        if (age <= 0) {
            throw IllegalArgumentException("나이는 ${age}일 수 없습니다.")
        }
        println("초기화 블록")
    }

    // 부생성자
    constructor(name: String): this(name, 1) {
        println("부생성자 1")
    }

    constructor(): this("홍길동") {
        println("부생성자 2")
    }

    // 커스텀 Getter
    val isAdult: Boolean
        get() = this.age >= 20

    /* 커스텀 Getter
    val isAdult: Boolean
        get() {
            return this.age >= 20
        }
     */

    /*
    fun isAdult(): Boolean {
        return this.age >= 20
    }
    */
}

/* 정석적인 방법
class Person constructor(name: String, age: Int) {
    val name: String = name;
    var age: Int = age

    init {
        if (age <= 0) {
            throw IllegalArgumentException("나이는 ${age}일 수 없습니다.")
        }
    }

    constructor(name: String): this(name, 1)

    // 부생성자
    constructor(name: String): this(name, 1) {
        println("부생성자 1")
    }

    constructor(): this("홍길동") {
        println("부생성자 2")
    }

    // Getter, Setter 생략 가능
}
*/