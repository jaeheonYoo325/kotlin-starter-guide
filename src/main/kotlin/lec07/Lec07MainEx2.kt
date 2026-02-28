package lec07

fun main() {
    val printer = KotlinFilePrinter()
    printer.readFile()

    val printer2 = KotlinFilePrinter()
    printer2.readFileV2("a.txt")
}

