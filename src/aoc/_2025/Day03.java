package aoc._2025;

import aoc.util.Utils;
import java.io.IOException;

public class Day03 {

    public static long solve(String[] input, int batteries) {
        long totalJoltage = 0;
        for (String bank : input) {
            int low = 0;
            String activeBatteries = "";
            for (int i = 0; i < batteries; i++) {
                char max = 0;
                for (int j = low; j < bank.length() - (batteries - 1) + i; j++) {
                    if (bank.charAt(j) > max) {
                        max = bank.charAt(j);
                        low = j+1;
                    }
                }
                activeBatteries += max;
            }
            totalJoltage += Long.parseLong(activeBatteries);
        }
        return totalJoltage;
    }

    public static void main(String[] args) throws IOException {
        Utils.printResult(solve(Utils.readInput("/2025/Day03.txt"), 2),
                          solve(Utils.readInput("/2025/Day03.txt"), 12));
    }
}
