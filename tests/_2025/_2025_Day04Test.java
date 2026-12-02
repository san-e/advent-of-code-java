package _2025;

import aoc._2025.Day04;
import aoc.util.Utils;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class _2025_Day04Test {

    @Test
    void part1Test() throws IOException {
        assertEquals(13, Day04.solve(Utils.readInput("/2025/Day04.txt"), false));
    }

    @Test
    void part2Test() throws IOException {
        assertEquals(43, Day04.solve(Utils.readInput("/2025/Day04.txt"), true));
    }
}
