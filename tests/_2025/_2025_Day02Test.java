package _2025;

import aoc._2025.Day02;
import aoc.util.Utils;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.assertEquals;

class _2025_Day02Test {

    @Test
    void part1Test() throws IOException {
        assertEquals(1227775554L, Day02.solve(Utils.readInput("/2025/Day02.txt"), false));
    }

    @Test
    void part2Test() throws IOException {
        assertEquals(4174379265L, Day02.solve(Utils.readInput("/2025/Day02.txt"), true));
    }
}
