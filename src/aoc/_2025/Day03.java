package aoc._2025;

import aoc.util.Utils;

import java.io.IOException;

public class Day03 {

    public static int solve(String[] input, boolean part2) {
        int totalJoltage = 0;
        for (String bank : input) {
            int iterations = part2 ? 12 : 2;
            int[] max = new int[iterations];
            int[] maxIndices = new int[iterations];
            
            for (int i = 0; i < iterations; i++) {
                int upperBound = bank.length();
                upperBound -= i == 0 ? 1 : 0;
                
                int startIndex = i == 0 ? 0 : maxIndices[i-1];
                
                for (int j = startIndex; j < upperBound; j++) {
                    int digit = bank.charAt(j) - 48;
                    if (digit > max[i]) { // ASSUMING all characters are from 0-9
                        max[i] = digit;
                        maxIndices[i] = j;
                    }
                }
            }
            for (int i = 0; i < ; i++) {
                
            }
            totalJoltage += Integer.parseInt("" + max0 + max1);
        }
        return totalJoltage;
    }

    public static void main(String[] args) throws IOException {
        Utils.printResult(solve(Utils.readInput("/2025/Day03.txt"), false), null);
    }
}
