package aoc._2025.day02;

import aoc.util.Utils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Day02 {
    public static long solve(String[] input, boolean part2) {
        String in = input[0];
        String[] ranges = in.split(",");
        long sumOfIds = 0;
        for (String range : ranges) {
            String[] bounds = range.split("-");
            for (long i = Long.parseLong(bounds[0]); i <= Long.parseLong(bounds[1]); i++) {
                String stringRepresentation = Long.toString(i);
                for (int j = 2; j <= stringRepresentation.length(); j++) {
                    if (!part2 && stringRepresentation.length() % 2 != 0) {
                        break;
                    }
                    boolean matched = true;
                    List<String> substrings = new ArrayList<>();
                    for (int k = 0; k < stringRepresentation.length(); k += stringRepresentation.length() / j) {
                        substrings.add(stringRepresentation.substring(k, Math.min(stringRepresentation.length(), k + stringRepresentation.length() / j)));
                    }
                    for (int k = 0; k < substrings.size() - 1; k++) {
                        if (!substrings.get(k).equals(substrings.get(k + 1))) {
                            matched = false;
                            break;
                        }
                    }
                    sumOfIds += matched ? i : 0;
                    if (!part2 || matched)
                        break;
                }
            }
        }
        return sumOfIds;
    }

    public static void main(String[] args) throws IOException {
        Utils.printResult(solve(Utils.readInput("/2025/Day02.txt"), false),
                          solve(Utils.readInput("/2025/Day02.txt"), true));
    }
}
