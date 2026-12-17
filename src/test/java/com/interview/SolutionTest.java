package com.interview;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    @DisplayName("Set the value in the memory")
    void twoSum_basicCase() {
        var result = solution.memory.setValue("1", "3");
        assertEquals(result,"3")
    }
}
