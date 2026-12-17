package com.interview;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    @DisplayName("Two Sum - basic case")
    void twoSum_basicCase() {
        var result = solution.twoSum(new int[]{2, 7, 11, 15}, 9);
        assertArrayEquals(new int[]{0, 1}, result);
    }

    @Test
    @DisplayName("Two Sum - no solution")
    void twoSum_noSolution() {
        var result = solution.twoSum(new int[]{1, 2, 3}, 10);
        assertArrayEquals(new int[]{}, result);
    }

    @Test
    @DisplayName("Record works correctly")
    void record_worksCorrectly() {
        var pair = new Solution.Pair<>("key", 42);
        assertEquals("key", pair.key());
        assertEquals(42, pair.value());
    }

    @Test
    @DisplayName("List.of creates immutable list")
    void listOf_createsImmutableList() {
        var items = solution.getDefaultItems();
        assertEquals(3, items.size());
        assertThrows(UnsupportedOperationException.class, () -> items.add("new"));
    }
}
