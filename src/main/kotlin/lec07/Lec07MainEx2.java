package lec07;


import java.io.IOException;

public class Lec07MainEx2 {

    public static void main(String[] args) throws IOException {
        JavaFilePrinter printer = new JavaFilePrinter();
        printer.readFile();

        JavaFilePrinter printer2 = new JavaFilePrinter();
        printer2.readFileV2("a.txt");
    }
}
