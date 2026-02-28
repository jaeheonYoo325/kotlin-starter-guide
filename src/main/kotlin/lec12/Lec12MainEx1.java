package lec12;

public class Lec12MainEx1 {
    public static void main(String[] args) {
        // companion object 이름이 없는 경우
        // KotlinPerson.Companion.newBaby("ABC");

        KotlinPerson.Factory.newBaby("ABC");

        // newBaby 함수에 @JvmStatic 지정
        // KotlinPerson.newBaby("ABC");
    }
}
