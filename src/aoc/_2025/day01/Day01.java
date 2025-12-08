package aoc._2025.day01;

import aoc.util.Utils;
import java.io.IOException;

public class Day01 {

    public static int part1(String[] input, boolean part2) {
        int position = 50;
        int zeroes = 0;

        for (String instruction : input) {
            switch (instruction.charAt(0)) {
                case 'R': {
                    int value = Integer.parseInt(instruction.substring(1));

                    if (part2)
                        zeroes += (position + value) / 100;

                    position = (position + value) % 100;
                    break;
                }
                case 'L': {
                    int value = Integer.parseInt(instruction.substring(1));

                    if (part2) {
                        zeroes += (position - value) <= 0 && position > 0 ? 1 : 0;
                        zeroes += Math.abs((position - value) / 100);
                    }

                    position = (((position - value) % 100) + 100) % 100;
                    break;
                }
            }
            if (!part2)
                zeroes += position == 0 ? 1 : 0;
        }

        return zeroes;
    }


    public static void main(String[] args) throws IOException {
        Utils.printResult(  part1(Utils.readInput("/2025/Day01.txt"), false),
                            part1(Utils.readInput("/2025/Day01.txt"), true));
    }

}
