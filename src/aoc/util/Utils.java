package aoc.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;


public class Utils {
    public static String[] readInput(String resourcePath) throws IOException {
        InputStream is = Utils.class.getResourceAsStream(resourcePath);
        if (is == null) {
            throw new IOException("Resource not found: " + resourcePath);
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
            List<String> lines = reader.lines().toList();
            return lines.toArray(new String[0]);
        }
    }

    public static void printResult(Object result1, Object result2) {
        System.out.println("Part 1: " + result1 +"\nPart 2: " + result2);
    }
}
