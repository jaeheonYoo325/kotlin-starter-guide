package lec08;

import java.util.Arrays;
import java.util.List;

public class Lec08MainEx4 {

    public static void main(String[] args) {
        printAll("A", "B", "C");
        System.out.println("=====================");

        List<String> strings = Arrays.asList("A", "B", "C");
        printAll(String.valueOf(strings));
    }

    public static void printAll(String... strings) {
        for (String str : strings) {
            System.out.println(str);
        }
    }
}
