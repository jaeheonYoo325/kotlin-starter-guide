package lec08;

public class Lec08MainEx1 {

    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 20;

        int result = 0;
        result = max(num1, num2);
        System.out.println("result = " + result);

    }

    public static int max(int a, int b) {
        if (a > b) {
            return a;
        }
        return b;
    }
}
