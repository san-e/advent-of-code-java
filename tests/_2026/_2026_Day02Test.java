package _2026;

import aoc._2026.Day02;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class _2026_Day02Test {

    @Test
    void part1Test() throws IOException {
        String[][] x = {
                {"obbvb"}, {"roygbv"}, {"vbgyor"}, {"vvvvvv"}
        };
        assertEquals(16, Day02.solve(x[0], false));
        assertEquals(11, Day02.solve(x[1], false));
        assertEquals(30, Day02.solve(x[2], false));
        assertEquals(35, Day02.solve(x[3], false));
    }

    @Test
    void part2Test() throws IOException {
        String[][] x = {
                {"rybryb"}, {"vrvbvg"}, {"groovyyoyo"}, {"roygbvroygbvroygbv"}
        };
        assertEquals(32, Day02.solve(x[0], true));
        assertEquals(33, Day02.solve(x[1], true));
        assertEquals(55, Day02.solve(x[2], true));
        assertEquals(103, Day02.solve(x[3], true));
    }
}
