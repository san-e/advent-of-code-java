package aoc._2025.day02;

import aoc.util.Utils;
import java.io.IOException;

public class Day02 {

    public static long part1(String[] input) {
        String in = input[0];
        String[] ranges = in.split(",");
        long sumOfIds = 0;
        for (String range : ranges) {
            String[] bounds = range.split("-");
            for (long i = Long.parseLong(bounds[0]); i <= Long.parseLong(bounds[1]); i++) {
                //
                String stringRepresentation = Long.toString(i);
                int midpoint = stringRepresentation.length() / 2;
                String sideA = stringRepresentation.substring(0, midpoint);
                String sideB = stringRepresentation.substring(midpoint);
                if (sideA.equals(sideB)) {
                    sumOfIds += i;
                }
            }
        }

        return sumOfIds;
    }

    public static void main(String[] args) throws IOException {
        Utils.printResult(part1(Utils.readInput("/2025/Day02.txt")), null);
    }
}
