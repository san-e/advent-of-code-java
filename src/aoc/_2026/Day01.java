package aoc._2026;

import aoc.util.Utils;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class Day01 {

    public static int solve(String[] input, boolean part2) {
        var l = Arrays.stream(input)
                .distinct()
                .sorted(Comparator.comparingInt(x -> (part2 ? 1 : -1) * Collections.frequency(Arrays.asList(input), x)))
                .map(x -> (Integer) Integer.parseInt(x))
                .toList();

        return l.get(0) * l.get(1) * l.get(2);
    }

    public static void main(String[] args) throws IOException {
        Utils.printResult(
                (Object)solve(Utils.readInput("/2026/Day01.txt"), false),
                (Object)solve(Utils.readInput("/2026/Day01.txt"), true)
        );
    }
}
