package aoc._2025;

import aoc.util.Utils;

import java.io.IOException;

public class Day04 {

    private static int getAdjacentRolls(String[] input, int y, int x) {
        int adjacentRolls = 0;
        int[][] offsets = {
                {-1, -1}, {-1, 0}, {-1, 1},
                { 0, -1},          { 0, 1},
                { 1, -1}, { 1, 0}, { 1, 1}
        };

        for (int[] o : offsets) {
            int ny = y + o[0];
            int nx = x + o[1];
            if (ny >= 0 && ny < input.length &&
                    nx >= 0 && nx < input[ny].length()) {
                if (input[ny].charAt(nx) == '@') {
                    adjacentRolls++;
                }
            }
        }
        return adjacentRolls;
    }

    public static int solve(String[] input, boolean part2) {
        int accessibleRolls = 0;
        int oldAccessibleRoles;
        do {
            oldAccessibleRoles = accessibleRolls;
            int[][] toUpdate = new int[input.length][input[0].length()];
            for (int y = 0; y < input.length; y++) {

                for (int x = 0; x < input[y].length(); x++) {
                    if (input[y].charAt(x) != '@') {
                        continue;
                    }

                    if (getAdjacentRolls(input, y, x) < 4) {
                        accessibleRolls++;
                        toUpdate[y][x] = 1;
                    }
                }
            }

            for (int y = 0; y < input.length; y++) {
                StringBuilder builder = new StringBuilder(input[y]);
                for (int x = 0; x < input[y].length(); x++) {
                    if (toUpdate[y][x] == 1) {
                        builder.setCharAt(x, '.');
                    }
                }
                input[y] = builder.toString();
            }
        } while (oldAccessibleRoles != accessibleRolls && part2);
        return accessibleRolls;
    }

    public static void main(String[] args) throws IOException {
        Utils.printResult(solve(Utils.readInput("/2025/Day04.txt"), false),
                          solve(Utils.readInput("/2025/Day04.txt"), true));
    }
}
