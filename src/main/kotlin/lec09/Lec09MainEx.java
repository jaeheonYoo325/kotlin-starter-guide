package lec09;

public class Lec09MainEx {

    public static void main(String[] args) {
        JavaPerson person = new JavaPerson("김아무개", 100);
        System.out.println(person.getName());

        person.setAge(10);
        System.out.println(person.getAge());

        System.out.println("======================");

        JavaPerson person2 = new JavaPerson("최아무개");
        System.out.println(person2.getName());
        System.out.println(person2.getAge());

        System.out.println("======================");

        JavaPerson person3 = new JavaPerson();
        System.out.println(person3.getName());
        System.out.println(person3.getAge());

    }
}
