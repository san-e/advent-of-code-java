package _2025;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import aoc._2025.day01.Day01;
import aoc.util.Utils;

import java.io.IOException;

class Day01Test {

    @Test
    void part1Test() throws IOException {
        assertEquals(3, Day01.part1(Utils.readInput("/2025/Day01.txt"), false));
    }

    @Test
    void part2Test() throws IOException {
        assertEquals(6, Day01.part1(Utils.readInput("/2025/Day01.txt"), true));
    }
}
