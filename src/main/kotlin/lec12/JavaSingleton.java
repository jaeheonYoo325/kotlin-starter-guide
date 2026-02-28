package lec12;


public class JavaSingleton {
    private static final JavaSingleton INSTANCE = new JavaSingleton();

    private int a = 0;

    private JavaSingleton() {}

    public static JavaSingleton getInstance() {
        return INSTANCE;
    }

    public void increment() {
        a += 10;
    }

    public int getValue() {
        return a;
    }
}
