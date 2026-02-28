package lec12;

public class Lec12MainEx2 {
    public static void main(String[] args) {
        JavaSingleton javaSingleton = JavaSingleton.getInstance();

        System.out.println(javaSingleton.getValue());
        javaSingleton.increment();
        System.out.println(javaSingleton.getValue());


    }
}
