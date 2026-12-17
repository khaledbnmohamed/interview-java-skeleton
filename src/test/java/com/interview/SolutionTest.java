package com.interview;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    @DisplayName("Two Sum - basic case")
    void setValueInMemory() {
        var result = solution.evaluate(List.of("5", "4", "-","10", "+"));
        assertEquals(11, result);
    }

    @Test
    @DisplayName("Two Sum - basic case")
    void array1() {
        var result = solution.evaluate(List.of("5"));
        assertEquals(5, result);
    }

    @Test
    @DisplayName("Two Sum - basic case")
    void array3() {
        assertThrows(IllegalArgumentException.class, ()-> solution.evaluate(List.of("hi")));

    }

    @Test
    @DisplayName("Two Sum - basic case")
    void array2() {
        assertThrows(IllegalArgumentException.class, ()-> solution.evaluate(List.of("5", "10")));
    }



//    @Test
//    @DisplayName("Two Sum - basic case")
//    void overRideValue() {
//        solution.setValueInMemory("1", "khaled");
//        var result1 = solution.getValue("1");
//        assertEquals("khaled", result1);
//        solution.setValueInMemory("1", "test");
//        var result = solution.getValue("1");
//        assertEquals("test", result);
//
//    }


//    @Test
//    @DisplayName("Two Sum - basic case")
//    void coupleOfInsertions() {
//        solution.setValueInMemory("1", "khaled");
//        var result1 = solution.getValue("1");
//        assertEquals("khaled", result1);
//        solution.setValueInMemory("2", "test");
//        assertEquals("khaled", solution.getValue("1"));
//        assertEquals("test", solution.getValue("2"));
//
//    }


}
