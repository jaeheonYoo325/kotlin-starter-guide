package lec12;

/**
 * static : 클래스가 인스턴스화 될 때 새로운 값이 복제되는게 아니라
 *          정적으로 인스턴스끼리의 값을 공유
 */
public class JavaPerson {

    private static final int MIN_AGE = 1;

    public static JavaPerson newBaby(String name) {
        return new JavaPerson(name, MIN_AGE);
    }

    private String name;

    private int age;

    public JavaPerson(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
