package aoc._2026;

import aoc.util.Utils;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

public class Day02 {

    private static int distance(String base, char start, char search) {
        int startIdx = base.indexOf(start);
        int searchIdx = base.indexOf(search);
        if (startIdx < searchIdx) {
            return searchIdx - startIdx;
        }
        return base.length() - Math.abs(startIdx - searchIdx);
    }

    public static int solve(String[] input, boolean part2) {
        String base = "roygbv";
        String in = input[0];
        char[] ch = in.toCharArray();
        if (part2) {
            String order = "rvbgyo";

            ch = in.chars()
                    .boxed()
                    .sorted(Comparator.comparingInt(order::indexOf))
                    .map(c -> String.valueOf((char) c.intValue()))
                    .collect(Collectors.joining())
                    .toCharArray();
        }

        char previous = 'r';
        int d = 0;
        for (char current : ch) {
            d += distance(base, previous, current);
            previous = current;
        }
        return d;
    }

    public static void main(String[] args) throws IOException {
        Utils.printResult(
                solve(Utils.readInput("/2026/Day02.txt"), false),
                solve(Utils.readInput("/2026/Day02.txt"), true)
        );
    }
}
