package lec03;

public class Lec03MainEx2 {

    public static void main(String[] args) {

    }

    public static void printAgeIfPerson1(Object obj) {
        if (obj instanceof Person) {
            Person person = (Person) obj;
            System.out.println(person.getAge());
        }
    }

    public static void printAgeIfPerson2(Object obj) {
        if (!(obj instanceof Person)) {
            Person person = (Person) obj;
            System.out.println(person.getAge());
        }
    }
}
