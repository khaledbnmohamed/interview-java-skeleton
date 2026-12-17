package com.interview;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    @DisplayName("Two Sum - basic case")
    void setValueInMemory() {
        var result = solution.setValueInMemory("1", "test");
        assertEquals("test", result);
    }


    @Test
    @DisplayName("Two Sum - basic case")
    void overRideValue() {
        solution.setValueInMemory("1", "khaled");
        var result1 = solution.getValue("1");
        assertEquals("khaled", result1);
        solution.setValueInMemory("1", "test");
        var result = solution.getValue("1");
        assertEquals("test", result);

    }



    @Test
    void getValueFromMemory() {
        solution.setValueInMemory("1", "khaled");
        var result = solution.getValue("1");
        assertEquals("khaled", result);
    }



    @Test
    void deleteValueFromMemory() {
        solution.setValueInMemory("1", "khaled");
        solution.deleteValue("1");
        var result = solution.getValue("1");
        assertNull(result);
    }

}
