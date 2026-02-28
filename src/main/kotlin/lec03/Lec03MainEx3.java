package lec03;

public class Lec03MainEx3 {

    public static void main(String[] args) {
        Person person = new Person("김아무개", 100);
        String log = String.format("사람의 이름은 %s이고, 나이는 %s세 입니다.", person.getName(), person.getAge());
        System.out.println(log);

        System.out.println("===========================");

        String strIdx = "ABCDE";
        char ch = strIdx.charAt(1);
        System.out.println(ch);

    }
}
