package lec11;

public class JavaStringUtils {

    private JavaStringUtils() {}

    public boolean isDirectoryPath(String path) {
        return path.endsWith("/");
    }
}
