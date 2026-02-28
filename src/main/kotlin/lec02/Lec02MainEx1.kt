package lec02

fun main() {
    val str: String? = "ABC"
    // println(str.length) 컴파일 오류 발생

    println(str?.length)

    // Safe Call과 Elvis 연산자 활용
    val str1: String? = null
    println(str1?.length ?: 0)

    // !! 연산자 활용
    println(startsWith("ABC"))
}

fun startsWithA1(str: String?): Boolean {
    // 코틀린 스타일
    return str?.startsWith("A") ?: throw IllegalArgumentException("null이 들어왔습니다.");

    // 자바 스타일
    /*
    if (str == null) {
        throw IllegalArgumentException("null이 들어왔습니다.");
    }
    return str.startsWith("A")
    */
}

fun startsWithA2(str: String?): Boolean? {
    // 코틀린 스타일
    return str?.startsWith("A")

    /* 자바 스타일
    if (str == null) {
        return null
    }
    return str.startsWith("A")
    */
}

fun startsWithA3(str: String?): Boolean {
    // 코틀린 스타일
    return str?.startsWith("A") ?: false

    /* 자바 스타일
    if (str == null) {
        return false;
    }
    return str.startsWith("A")
    */
}

fun startsWith(str: String?): Boolean {
    // !! 는 절대 null 들어올 수 없다는 의미
    // 절대 null 들어올 수 없을 경우에만 사용
    return str!!.startsWith("A")
}