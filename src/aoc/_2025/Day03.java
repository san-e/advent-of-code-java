package aoc._2025;

import aoc.util.Utils;

import java.io.IOException;

public class Day03 {

    private static int part1(String[] input) {
        int totalJoltage = 0;
        for (String bank : input) {
            int[] max = new int[2];
            int[] maxIndices = new int[2];

            for (int j = 0; j < bank.length() - 1; j++) {
                int digit = bank.charAt(j) - 48; // ASSUMING all characters are from 0-9
                if (digit > max[0]) {
                    max[0] = digit;
                    maxIndices[0] = j;
                }
            }

            for (int j = maxIndices[0] + 1; j < bank.length(); j++) {
                int digit = bank.charAt(j) - 48;
                if (digit > max[1]) {
                    max[1] = digit;
                    maxIndices[1] = j;
                }
            }
            totalJoltage += Integer.parseInt("" + max[0] + max[1]);
        }
        return totalJoltage;
    }

    public static int solve(String[] input, boolean part2) {
        return part2 ? null : part1(input);
    }

    public static void main(String[] args) throws IOException {
        Utils.printResult(solve(Utils.readInput("/2025/Day03.txt"), false), null);
    }
}
