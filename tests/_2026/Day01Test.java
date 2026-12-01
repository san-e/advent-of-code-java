package _2026;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import aoc._2026.Day01;
import aoc.util.Utils;

import java.io.IOException;

class Day01Test {

    @Test
    void part1Test() throws IOException {
        assertEquals(186276, Day01.solve(Utils.readInput("/2026/Day01.txt")));
    }

//    @Test
//    void part2Test() throws IOException {
//        assertEquals(6, Day01.solve(Utils.readInput("/2025/Day01.txt"), true));
//    }
}
