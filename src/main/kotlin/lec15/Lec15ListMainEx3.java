package lec15;

import java.util.Arrays;
import java.util.List;

public class Lec15ListMainEx3 {

    public static void main(String[] args) {
        // 가변
        final List<Integer> numbers = Arrays.asList(100, 200);

        // 하나를 가져오기
        System.out.println(numbers.get(0));

        // For Each
        for (int number : numbers) {
            System.out.println(numbers);
        }

        // 전통적인 For문
        for (int i = 0; i < numbers.size(); i++) {
            System.out.printf("%s %s\n", i, numbers.get(i));
        }
    }
}
