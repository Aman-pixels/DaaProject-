package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileHandler {
    
    public static String readFile(String filepath) throws IOException {
        Path path = Paths.get(filepath);
        return new String(Files.readAllBytes(path), "UTF-8");
    }

    public static void writeFile(String filepath, String content) throws IOException {
        Path path = Paths.get(filepath);
        Files.write(path, content.getBytes("UTF-8"));
    }
}
